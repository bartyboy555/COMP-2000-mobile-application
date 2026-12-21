package com.example.comp_2000_mobile_application.activities.manager;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.adapters.UserAdapter;
import com.example.comp_2000_mobile_application.database.EmployeeService;
import com.example.comp_2000_mobile_application.models.UserModel;

import java.util.ArrayList;

public class ManageUsers extends AppCompatActivity {

    RecyclerView usersRecyclerView;

    UserAdapter userAdapter;

    ArrayList<UserModel> users;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.manage_users);


        // get xml resources
        usersRecyclerView = findViewById(R.id.usersRecyclerView);

        // set up recycler view
        usersRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        users = new ArrayList<>();

        userAdapter = new UserAdapter(users);

        usersRecyclerView.setAdapter(userAdapter);

        // get users from api
        Toast.makeText(this, "getting users wait a second please", Toast.LENGTH_SHORT).show();
        loadUsers();
    }

    private void loadUsers() {

        EmployeeService.getAllUsers(this ,response -> {

            users.clear();

            if (response.getUsers() != null) {
                users.addAll(response.getUsers());
            }

            userAdapter.notifyDataSetChanged();
        }, error -> {
            error.printStackTrace();

            Toast.makeText(this, "Unable to retrieve users", Toast.LENGTH_SHORT).show();
        });


    }
}