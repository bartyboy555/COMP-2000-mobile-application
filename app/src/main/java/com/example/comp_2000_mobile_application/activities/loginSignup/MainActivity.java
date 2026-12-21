package com.example.comp_2000_mobile_application.activities.loginSignup;

import static android.app.PendingIntent.getActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.activities.Homepage;
import com.example.comp_2000_mobile_application.activities.manager.ManagerHomepage;
import com.example.comp_2000_mobile_application.database.EmployeeService;

public class  MainActivity extends AppCompatActivity {

    // all declarations before anything is created on activity


    // creating constants for shared preferences

    public static final String USER_SESSION = "user_session";

    public static final String USERNAME = "username";

    public static final String USER_TYPE = "user_type";

    SharedPreferences sharedPreferences;
    String sessionUsername, sessionUserType;

    Button loginBtn;
    EditText et_userName, et_password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        et_userName = findViewById(R.id.editTextUsername);
        et_password = findViewById(R.id.editTextPassword);
        loginBtn = findViewById(R.id.loginBtnView);

        // getting data stored in shared preferences for user sessions
        sharedPreferences = getSharedPreferences(USER_SESSION, Context.MODE_PRIVATE);

        // getting username and type if there is any stored in session
        // otherwise set default to null
        sessionUsername = sharedPreferences.getString(USERNAME, null);
        sessionUserType = sharedPreferences.getString(USER_TYPE, null);

        // if session fields are null then user is not logged in otherwise log in user
        if (sessionUsername != null && sessionUserType !=null) {
            if (sessionUserType.equalsIgnoreCase("Manager")) {
                Intent i = new Intent(MainActivity.this, ManagerHomepage.class);
                startActivity(i);
                finish();
            }else {
                Intent i = new Intent(MainActivity.this, Homepage.class);
                startActivity(i);
                finish();
            }
        }


        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = et_userName.getText().toString().trim();
                String password = et_password.getText().toString();

                // check if inputs are empty
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                    return;
                }

                EmployeeService.loginUser(MainActivity.this, username, password, new EmployeeService.loginCallBack() {
                    @Override
                    public void onSuccess(String userType) {
                        // display success message
                        Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();

                        // start user session and store user info throughout activities
                        SharedPreferences.Editor editor = sharedPreferences.edit();

                        // add username and type to user session
                        editor.putString(USERNAME, username);
                        editor.putString(USER_TYPE, userType);

                        // save data with key and value
                        editor.apply();

                        // navigate to manager homepage if user is manager
                        if (userType.equalsIgnoreCase("Manager")) {
                            Intent i = new Intent(MainActivity.this, ManagerHomepage.class);
                            startActivity(i);
                        }
                        // navigate to normal homepage if user is employee
                        else if (userType.equalsIgnoreCase("Employee")) {
                            Intent i = new Intent(MainActivity.this, Homepage.class);
                            startActivity(i);
                        }

                    }

                    @Override
                    public void onFailure(String message) {
                        // display error message
                        Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();


                    }
                });

            }
        });

    }


    public void launchSignUp (View v) {
        // logs in user and sends them to homepage
        Intent i = new Intent(this, SignUp.class);
        startActivity(i);
    }
}