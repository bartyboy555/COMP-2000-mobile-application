package com.example.comp_2000_mobile_application.models;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

// class added because api returns json array with outer object "users"
// separates outer object from inner array allowing array to be parsed into an adapter
public class UsersResponse {

    @SerializedName("users")
    private ArrayList<UserModel> users;

    public ArrayList<UserModel> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<UserModel> users) {
        this.users = users;
    }
}
