package com.example.comp_2000_mobile_application.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.activities.createBooking.ViewAvailableRooms;

public class Homepage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.homepage);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void launchAvailableRooms (View v) {
        // logs in user and sends them to homepage
        Intent i = new Intent(this, ViewAvailableRooms.class);
        startActivity(i);
    }

    public void launchYourBookings (View v) {
        // shows user their own bookings
        Intent i = new Intent(this, ViewOwnBookings.class);
        startActivity(i);
    }


}