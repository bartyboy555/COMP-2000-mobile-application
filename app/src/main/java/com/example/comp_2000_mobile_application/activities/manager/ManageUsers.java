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

        // set xml resources
        usersRecyclerView = findViewById(R.id.usersRecyclerView);

        // set up recycler view
        usersRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // initialise users list
        users = new ArrayList<>();

        // initialise adapter
        userAdapter = new UserAdapter(users, new UserAdapter.OnUserClickListener() {
            @Override
            public void onUserSetManager(UserModel user) {
                // set user to be a manager

                user.setUserType("Manager");

                EmployeeService.makeUserManager(ManageUsers.this, user.getUserName(), user);
                Toast.makeText(ManageUsers.this, "Promoting User to Manager please wait...", Toast.LENGTH_SHORT).show();
                loadUsers();
            }

            @Override
            public void onUserDelete(UserModel user) {
                // delete user
                EmployeeService.deleteUser(ManageUsers.this, user.getUserName());
                Toast.makeText(ManageUsers.this, "Deleting User please wait...", Toast.LENGTH_SHORT).show();
                loadUsers();
            }
        });

        usersRecyclerView.setAdapter(userAdapter);

        // get users from API
        Toast.makeText(this, "Getting users, please wait...", Toast.LENGTH_SHORT).show();

        loadUsers();
    }

    private void loadUsers() {

        EmployeeService.getAllUsers(this, response -> {

            users.clear();

            if (response.getUsers() != null) {
                users.addAll(response.getUsers());
            }

            userAdapter.notifyDataSetChanged();

        }, error -> {

            error.printStackTrace();

            Toast.makeText(this, "unable to get users", Toast.LENGTH_SHORT).show();

        });
    }
}