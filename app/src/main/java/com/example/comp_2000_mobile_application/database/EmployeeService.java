package com.example.comp_2000_mobile_application.database;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.comp_2000_mobile_application.models.UserModel;
import com.example.comp_2000_mobile_application.models.UsersResponse;
import com.google.gson.Gson;

import org.json.JSONException;
import org.json.JSONObject;

public class EmployeeService {

    private static final String BASE_URL =  "http://10.240.72.28/comp2000/coursework/";

    private static final String STUDENT_ID = "25100171";
    private static RequestQueue requestQueue;
    private static final Gson gson = new Gson();

    // initialize RequestQueue if needed
    private static void initQueue(Context context) {
        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(context.getApplicationContext());
        }
    }

    public static void addUser(Context context, UserModel userModel) {
        initQueue(context);
        String url = BASE_URL + "create_user/" + STUDENT_ID;

        try {
            JSONObject jsonRequest = new JSONObject(gson.toJson(userModel));

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, jsonRequest,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            //onSuccess - log the message from the api response
                            String message = response.optString("message", "User added successfully");
                            Log.d("EmployeeService", message);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            // error behaviour -log the error
                            Log.e("API_ERROR", "Error added user: " + error);

                            if (error.networkResponse !=null) {
                                // logs network error status code
                                Log.e("API_ERROR", "Status code: " + error.networkResponse.statusCode);

                                String responseBody = new String(error.networkResponse.data);

                                Log.e("API_ERROR", "Response body: " + responseBody);
                            } else {
                                Log.e("API_ERROR", "no network response received");
                            }

                        }
                    }
            );
            requestQueue.add(request);
        }catch (JSONException e) {
            Log.e("EmployeeError", "invalid JSON format" + e.getMessage());
        }
    }

    public interface loginCallBack {
        void onSuccess(String userType);
        void onFailure(String message);
    }

    public static void loginUser(Context context, String username, String password, loginCallBack callback) {
        initQueue(context);

        // encodes username in api url to give correct format for the api encase username has spaces or other special characters
        String url = BASE_URL + "read_user/" + STUDENT_ID + "/" + android.net.Uri.encode(username);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {
                    try {

                        // get nested user object
                        JSONObject user = response.getJSONObject("user");

                        String returnedUsername = user.getString("username");
                        String returnedPassword = user.getString("password");
                        String userType = user.getString("usertype");

                        // check credentials
                        if (username.equals(returnedUsername) && password.equals(returnedPassword)) {
                            callback.onSuccess(userType);
                        }else {
                            callback.onFailure("Incorrect username or password");
                        }
                    } catch (JSONException e) {
                        Log.e("LOGIN ERROR", "Error parsing user response", e);
                        callback.onFailure("unable to process login response");
                    }
                },

                error -> {
                    Log.e("LOGIN ERROR", "Login request failed", error);

                    if (error.networkResponse != null) {

                        int statusCode = error.networkResponse.statusCode;

                        if (statusCode == 404) {
                            callback.onFailure("User not found");
                        } else {
                            callback.onFailure("Login request failed: " + statusCode);
                        }

                    } else {
                        callback.onFailure("Unable to connect to server");
                    }
                }

        );

        requestQueue.add(request);
    }

    public static void getAllUsers(Context context,
        Response.Listener<UsersResponse> listener,
        Response.ErrorListener errorListener
    ) {
        initQueue(context);
        String url = BASE_URL + "read_all_users/" + STUDENT_ID;

        StringRequest request = new StringRequest(
                Request.Method.GET,
                url,
                response -> {
                    Gson gson = new Gson();

                    UsersResponse usersResponse =
                            gson.fromJson(response, UsersResponse.class);

                    listener.onResponse(usersResponse);
                },
                errorListener
        );

        requestQueue.add(request);

    }

    public static void makeUserManager(Context context, String username, UserModel user) {
        initQueue(context);
        String url = BASE_URL + "/update_user/" + STUDENT_ID + "/" + android.net.Uri.encode(username);

        try {
            JSONObject jsonRequest = new JSONObject(gson.toJson(user));

            // put request
            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.PUT,
                    url,
                    jsonRequest,

                    response -> {
                        Log.d("EmployeeService", "User updated successfully");
                    },

                    error -> {
                        Log.e("API_ERROR", "unable to update user", error);

                        if (error.networkResponse != null) {
                            Log.e("API_ERROR" ,"Status code:" + error.networkResponse.statusCode);
                        }
                    }
            );

            requestQueue.add(request);
        } catch (JSONException e) {
            Log.e("EmployeeService", "invalid JSON format", e);
        }
    }

    public static void deleteUser(Context context, String username) {
        initQueue(context);
        String url = BASE_URL + "/delete_user/" + STUDENT_ID + "/" + android.net.Uri.encode(username);

        StringRequest request = new StringRequest(
                Request.Method.DELETE,
                url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // on success
                        Log.d("EmployeeService", "user deleted successfully");
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        // on error
                        Log.e("API_ERROR", "Error deleting user: " + volleyError.getMessage());
                    }
                }
        );

        requestQueue.add(request);
    }

}
