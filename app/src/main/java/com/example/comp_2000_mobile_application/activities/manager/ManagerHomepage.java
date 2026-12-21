package com.example.comp_2000_mobile_application.activities.manager;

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
import com.example.comp_2000_mobile_application.activities.ViewOwnBookings;

public class ManagerHomepage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.manager_homepage);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void launchAvailableRooms (View v) {
        Intent i = new Intent(this, ViewAvailableRooms.class);
        startActivity(i);
    }

    public void launchPendingBookings (View v) {
        Intent i = new Intent(this, ViewPendingBookings.class);
        startActivity(i);
    }

    public void launchYourBookings (View v) {
        // shows user their own bookings
        Intent i = new Intent(this, ViewOwnBookings.class);
        startActivity(i);
    }

    public void launchManageUsers (View v) {
        // launches manage users page
        Intent i = new Intent (this, ManageUsers.class);
        startActivity(i);
    }
}