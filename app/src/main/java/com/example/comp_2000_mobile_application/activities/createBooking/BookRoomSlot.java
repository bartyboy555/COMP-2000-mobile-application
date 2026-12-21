package com.example.comp_2000_mobile_application.activities.createBooking;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.activities.Homepage;
import com.example.comp_2000_mobile_application.adapters.SlotAdapter;
import com.example.comp_2000_mobile_application.database.DataBaseHelper;
import com.example.comp_2000_mobile_application.models.BookingModel;
import com.example.comp_2000_mobile_application.models.BookingSlotModel;

import java.util.ArrayList;
import java.util.Calendar;

public class BookRoomSlot extends AppCompatActivity {

    public static final String USER_SESSION = "user_session";

    public static final String USERNAME = "username";

    public static final String USER_TYPE = "user_type";

    SharedPreferences userSession;


    private DatePickerDialog datePickerDialog;
    private Button dateButton;

    private TextView roomTitle;

    int roomId;

    String sessionUsername;

    String sessionUserType;

    String selectedDate;

    String todaysDate;

    RecyclerView slotsRecyclerView;

    DataBaseHelper dataBaseHelper;

    SlotAdapter slotAdapter;

    BookingModel bookingModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.book_room_slot);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //finding xml resources
        dateButton = findViewById(R.id.datePickerButton);
        roomTitle = findViewById(R.id.textViewRoomTitle);
        slotsRecyclerView = findViewById(R.id.slotTimesRecyclerView);

        // getting data passed from intent
        roomId = getIntent().getIntExtra("ROOM_ID", -1);
        String roomName = getIntent().getStringExtra("ROOM_NAME");

        // displays room selected as title of activity
        roomTitle.setText("Viewing slots for: "+ roomName);

        // calling shared preferences and collect username from session for booking details
        userSession = getSharedPreferences(USER_SESSION, Context.MODE_PRIVATE);
        sessionUsername = userSession.getString(USERNAME, null);
        sessionUserType = userSession.getString(USER_TYPE, null);

        Calendar today = Calendar.getInstance();

        selectedDate = getDatabaseDate(
                today.get(Calendar.DAY_OF_MONTH),
                today.get(Calendar.MONTH) + 1,
                today.get(Calendar.YEAR)
        );

        // sets date button to todays date
        dateButton.setText(getTodaysDate());

        dataBaseHelper = new DataBaseHelper(this);


        // configure recycler view

        slotsRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // initialize date picker
        initDatePicker();

        // load todays time slots
        loadAvailableSlots();


    }

    private void initDatePicker() {

        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {

                month = month + 1;

                // store date in database format
                selectedDate = getDatabaseDate(day, month, year);

                // display date to user
                dateButton.setText(makeDateString(day, month, year));

                // reload slots for selected date
                loadAvailableSlots();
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
            return "SEP";
        if (month == 10)
            return "OCT";
        if (month == 11)
            return "NOV";
        if (month == 12)
            return "DEC";
        //default
        return "JAN";

    }

    public void openDatePicker(View view) {
        // opens date picker when button is clicked
        datePickerDialog.show();
    }

    private ArrayList<BookingSlotModel> generateTimeSlots() {

        // generates time slots for selection in recycler view before updating to say if available or not

        ArrayList<BookingSlotModel> slots = new ArrayList<>();

        for (int hour = 9; hour < 17; hour++) {

            String startTime = String.format("%02d:00", hour);
            String endTime = String.format("%02d:00", hour + 1);

            slots.add(new BookingSlotModel(startTime, endTime, true));
        }

        return slots;
    }

    private void checkSlotAvailability(
            ArrayList<BookingSlotModel> slots,
            ArrayList<BookingModel> bookings
    ) {
        // checks availability of time slots by checking with the bookings in bookings data model filled with info from database
        for (BookingSlotModel slot : slots) {
            for (BookingModel booking : bookings) {
                if (slot.getStartTime().compareTo(booking.getEndTime()) < 0 &&
                    slot.getEndTime().compareTo(booking.getStartTime()) > 0) {
                    slot.setAvailable(false);
                    break;
                }
            }
        }
    }

    private void loadAvailableSlots() {

        // generate automatic unfilled in time slots
        ArrayList<BookingSlotModel> slots = generateTimeSlots();

        // get bookings from database using selected room and today's date (by default)
        ArrayList<BookingModel> bookings = dataBaseHelper.getRoomBookings(roomId, selectedDate);

        // check for booked slots and mark them unavailable
        checkSlotAvailability(slots, bookings);

        // create adapter if one doesnt exist
        if (slotAdapter == null) {
            slotAdapter = new SlotAdapter(slots, slot -> {

                // passing booking info into data model
                bookingModel = new BookingModel(-1, roomId, sessionUsername, selectedDate, slot.getStartTime(), slot.getEndTime(), "PENDING");

                boolean success = dataBaseHelper.addBooking(bookingModel);

                if (success) {
                    Toast.makeText(this, "Booking added wait for manager to confirm", Toast.LENGTH_SHORT).show();
                    if (sessionUserType.equals("Employee")) {
                        Intent i = new Intent(this, Homepage.class);
                        startActivity(i);
                    } else if (sessionUserType.equals("Manager")) {
                        Intent i = new Intent(this, Homepage.class);
                        startActivity(i);
                    }
                } else {
                    Toast.makeText(this, "added booking failed", Toast.LENGTH_SHORT).show();
                }


            });

            // attach adapter to recycler view
            slotsRecyclerView.setAdapter(slotAdapter);
        }else {
            // update existing adapter when date changes
            slotAdapter.updateSlots(slots);
        }
        Log.d("BookRoomSlot", "Time slots loaded for: " + selectedDate);
        Log.d("BookRoomSlot", "Bookings found: " + bookings.size());

    }

    private String getDatabaseDate(int day, int month, int year) {
        return String.format("%04d-%02d-%02d", year, month, day);
    }


}

