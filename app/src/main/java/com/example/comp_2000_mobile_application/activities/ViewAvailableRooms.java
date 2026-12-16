package com.example.comp_2000_mobile_application.activities;


import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.adapters.RoomAdapter;
import com.example.comp_2000_mobile_application.database.DataBaseHelper;
import com.example.comp_2000_mobile_application.models.RoomModel;

import java.util.ArrayList;
import java.util.Calendar;

public class ViewAvailableRooms extends AppCompatActivity {

    RecyclerView roomsRecyclerView;

    DataBaseHelper dataBaseHelper;
    RoomAdapter roomAdapter;

    Button selectRoomBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.view_available_rooms);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dataBaseHelper = new DataBaseHelper(this);

        roomsRecyclerView = findViewById(R.id.roomsRecyclerView);

        // configure recycler view

        roomsRecyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        // get rooms from database
        ArrayList<RoomModel> rooms = dataBaseHelper.getAllRooms();

        roomAdapter = new RoomAdapter(rooms, room -> {
            // sends user to book time slots when clicking button in menu
            Intent i = new Intent(ViewAvailableRooms.this, BookRoomSlot.class);

            // parses in data of room selected
            i.putExtra("ROOM_ID", room.getId());
            i.putExtra("ROOM_NAME", room.getRoomName());

            startActivity(i);
        });

        roomsRecyclerView.setAdapter(roomAdapter);

        selectRoomBtn = findViewById(R.id.viewRoomAvailabilityBtn);


    }

}