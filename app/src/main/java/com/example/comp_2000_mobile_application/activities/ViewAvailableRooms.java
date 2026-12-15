package com.example.comp_2000_mobile_application.activities;


import android.app.AlertDialog;
import android.app.DatePickerDialog;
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

    private DatePickerDialog datePickerDialog;
    private Button dateButton;

    RecyclerView roomsRecyclerView;

    DataBaseHelper dataBaseHelper;
    RoomAdapter roomAdapter;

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

        // date picker call and finding xml resource
        initDatePicker();
        dateButton = findViewById(R.id.datePickerButton);

        dataBaseHelper = new DataBaseHelper(this);

        roomsRecyclerView = findViewById(R.id.roomsRecyclerView);

        // configure recycler view

        roomsRecyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        // get rooms from database
        ArrayList<RoomModel> rooms = dataBaseHelper.getAllRooms();

        roomAdapter = new RoomAdapter(rooms);

        roomsRecyclerView.setAdapter(roomAdapter);
    }

    private void initDatePicker() {

        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {

               month = month + 1;
               String date = makeDateString(day, month, year);
               // changing button text to selected date
               dateButton.setText(getTodaysDate());
            }
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_LIGHT;

        datePickerDialog = new DatePickerDialog(this, style, dateSetListener, year, month, day);
        // setting minimum date for calendar to prevent bookings in past

        // using minimum date to midnight today so time is valid
        Calendar minDate = Calendar.getInstance();
        minDate.set(Calendar.HOUR_OF_DAY, 0);
        minDate.set(Calendar.MINUTE, 0);
        minDate.set(Calendar.SECOND, 0);
        minDate.set(Calendar.MILLISECOND, 0);

        datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());

    }

    // get today's date method
    private String getTodaysDate() {

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        month = month + 1;
        int day = cal.get(Calendar.DAY_OF_MONTH);
        return makeDateString(day, month, year);

    }

    private String makeDateString(int day, int month, int year) {

        // returns formated date
        return day + " " + getMonthFormat(month) + " " + year;
    }

    private String getMonthFormat(int month) {

        if (month == 1)
            return "JAN";
        if (month == 2 )
            return "FEB";
        if (month == 3)
            return "MAR";
        if (month == 4)
            return "APR";
        if (month == 5)
            return "MAY";
        if (month == 6)
            return "JUN";
        if (month == 7)
            return "JUL";
        if (month == 8)
            return "AUG";
        if (month == 9)
            return "OCT";
        if (month == 10)
            return "NOV";
        if (month == 11)
            return "DEC";
        if (month == 12)
            return "JAN";
        //default
        return "JAN";

    }

    public void openDatePicker(View view) {
        // opens date picker when button is clicked
        datePickerDialog.show();
    }
}