package com.example.comp_2000_mobile_application.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.database.DataBaseHelper;
import com.example.comp_2000_mobile_application.models.UserModel;

import java.util.List;

public class signUp extends AppCompatActivity {

    // references to buttons and controls on the layout

    Button btn_signUp, btn_viewUsers;
    EditText et_fname, et_lname, et_email, et_password;
    Switch sw_manager;
    ListView lv_userList;

    ArrayAdapter userArrayAdaptor;

    DataBaseHelper dataBaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // connecting button and edit text variables by id

        btn_signUp = findViewById(R.id.signUpButton);
        btn_viewUsers = findViewById(R.id.btn_viewUsers);
        et_fname = findViewById(R.id.enterFirstName);
        et_lname = findViewById(R.id.enterLastName);
        et_email = findViewById(R.id.signUpEmail);
        et_password = findViewById(R.id.signUpPassword);
        sw_manager = findViewById(R.id.sw_manager);
        lv_userList = findViewById(R.id.lv_userList);

        dataBaseHelper = new DataBaseHelper(signUp.this);


        userArrayAdaptor = new ArrayAdapter<UserModel>(signUp.this, android.R.layout.simple_list_item_1, dataBaseHelper.getAllUsers());
        lv_userList.setAdapter(userArrayAdaptor);

        // button listeners for the signup and view user buttons



        btn_signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                UserModel userModel;
                // getting text inputed from form into string variables for ease of use
                String fNameText = et_fname.getText().toString();
                String lNameText = et_lname.getText().toString();
                String emailText = et_email.getText().toString();
                String passwordText = et_password.getText().toString();


                // checks if any input fields are empty
                if (fNameText.isEmpty() || lNameText.isEmpty() || emailText.isEmpty() || passwordText.isEmpty()) {
                    Toast.makeText(signUp.this, "Please fill in all the fields", Toast.LENGTH_SHORT).show();
                }

                else {
                    // checks database for duplicate email
                    if (dataBaseHelper.checkDuplicateEmail(emailText)) {
                        Toast.makeText(signUp.this, "Email already exists, enter another email", Toast.LENGTH_SHORT).show();
                        return;
                    }


                    // proceeds if form is filled correctly
                    try {
                        // when passing the strings from edit text into user model remember the getText() otherwise it won't take the values
                        userModel = new UserModel(-1, fNameText, lNameText, emailText, passwordText, sw_manager.isChecked());

                        // button test message
                        Toast.makeText(signUp.this, userModel.toString(), Toast.LENGTH_SHORT).show();
                    } catch (Exception e) {
                        // error message
                        Toast.makeText(signUp.this, "Error signing up user", Toast.LENGTH_SHORT).show();
                        userModel = new UserModel(-1, "error", "error", "error", "error", false);
                    }

                    DataBaseHelper dataBaseHelper = new DataBaseHelper(signUp.this);

                    boolean success = dataBaseHelper.addOne(userModel);

                    Toast.makeText(signUp.this, "Success= " + success, Toast.LENGTH_SHORT).show();

                }

            }
        });

        // view all users button

        btn_viewUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                List<UserModel> allUsers = dataBaseHelper.getAllUsers();

                userArrayAdaptor = new ArrayAdapter<UserModel>(signUp.this, android.R.layout.simple_list_item_1, dataBaseHelper.getAllUsers());
                lv_userList.setAdapter(userArrayAdaptor);

                // button test message
                //Toast.makeText(signUp.this, allUsers.toString(), Toast.LENGTH_LONG).show();
            }
        });


    }
}