package com.example.comp_2000_mobile_application.activities.loginSignup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.database.DataBaseHelper;
import com.example.comp_2000_mobile_application.database.EmployeeService;
import com.example.comp_2000_mobile_application.models.UserModel;

public class SignUp extends AppCompatActivity {

    // references to buttons and controls on the layout

    Button btn_signUp;
    EditText et_username,et_fname, et_lname, et_email, et_password, et_contactnumber;
    Switch sw_manager;




    DataBaseHelper dataBaseHelper;
    EmployeeService employeeService;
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
        et_username = findViewById(R.id.signUpUsername);
        et_fname = findViewById(R.id.enterFirstName);
        et_lname = findViewById(R.id.enterLastName);
        et_email = findViewById(R.id.signUpEmail);
        et_password = findViewById(R.id.signUpPassword);
        et_contactnumber = findViewById(R.id.signUpContactNumber);
        sw_manager = findViewById(R.id.sw_manager);





        // button listeners for the signup and view user buttons



        btn_signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                UserModel userModel;

                // getting text inputed from form into string variables for ease of use
                String usernameText = et_username.getText().toString();
                String fNameText = et_fname.getText().toString();
                String lNameText = et_lname.getText().toString();
                String emailText = et_email.getText().toString();
                String passwordText = et_password.getText().toString();
                String contactNumberText = et_contactnumber.getText().toString();
                String userType;


                // checks if any input fields are empty
                if (fNameText.isEmpty() || lNameText.isEmpty() || emailText.isEmpty() || passwordText.isEmpty()) {
                    Toast.makeText(SignUp.this, "Please fill in all the fields", Toast.LENGTH_SHORT).show();
                    return;
                }


                // proceeds if form is filled correctly
                try {
                    // gets user type based on checkbox input
                    if (sw_manager.isChecked()) {
                        userType = "Manager";
                    } else {
                        userType = "Employee";
                    }
                    // when passing the strings from edit text into user model remember the getText() otherwise it won't take the values
                    userModel = new UserModel(usernameText, fNameText, lNameText, emailText, passwordText, contactNumberText, userType);

                    // button test message
                    //Toast.makeText(signUp.this, userModel.toString(), Toast.LENGTH_SHORT).show();
                    EmployeeService.addUser(SignUp.this, userModel);
                } catch (Exception e) {
                    // error message
                    Toast.makeText(SignUp.this, "Error signing up user", Toast.LENGTH_SHORT).show();
                }


                Toast.makeText(SignUp.this, "Sign up Successful", Toast.LENGTH_SHORT).show();

                Intent i = new Intent(SignUp.this, MainActivity.class);
                startActivity(i);




            }
        });



    }
}