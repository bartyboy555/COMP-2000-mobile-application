package com.example.comp_2000_mobile_application.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.database.DataBaseHelper;

public class  MainActivity extends AppCompatActivity {

    // all declarations before anything is created on activity

    DataBaseHelper dataBaseHelper;
    Button loginBtn;
    EditText et_email, et_password;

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

        dataBaseHelper = new DataBaseHelper(this);

        et_email = findViewById(R.id.editTextEmail);
        et_password = findViewById(R.id.editTextPassword);
        loginBtn = findViewById(R.id.loginBtnView);

        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isUserLogged = dataBaseHelper.checkLoginDetails(et_email.getText().toString(), et_password.getText().toString());
                if (isUserLogged) {
                    Intent i = new Intent(MainActivity.this, homepage.class);
                    startActivity(i);
                }
            }
        });

    }

    /*public void loginUser (View v) {
        // logs in user and sends them to homepage
        Intent i = new Intent(this, homepage.class);
        startActivity(i);
    }
    */


    public void launchSignUp (View v) {
        // logs in user and sends them to homepage
        Intent i = new Intent(this, signUp.class);
        startActivity(i);
    }
}