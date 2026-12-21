package com.example.comp_2000_mobile_application.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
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
import com.example.comp_2000_mobile_application.activities.manager.ViewPendingBookings;
import com.example.comp_2000_mobile_application.adapters.BookingAdapter;
import com.example.comp_2000_mobile_application.adapters.RoomAdapter;
import com.example.comp_2000_mobile_application.database.DataBaseHelper;
import com.example.comp_2000_mobile_application.models.BookingModel;
import com.example.comp_2000_mobile_application.models.RoomModel;

import java.util.ArrayList;
import java.util.Calendar;

public class ViewOwnBookings extends AppCompatActivity {

    public static final String USER_SESSION = "user_session";

    public static final String USERNAME = "username";

    public static final String USER_TYPE = "user_type";

    SharedPreferences userSession;

    String sessionUsername, sessionUserType;

    boolean manager;

    RecyclerView bookingsRecyclerView;

    DataBaseHelper dataBaseHelper;

    BookingAdapter bookingAdapter;


    TextView noBookings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.view_own_bookings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // finding xml resources
        bookingsRecyclerView = findViewById(R.id.bookingsRecyclerView);
        noBookings = findViewById(R.id.textViewNoBookings);

        // getting data stored in shared preferences for user sessions
        userSession = getSharedPreferences(USER_SESSION, Context.MODE_PRIVATE);


        // getting username and type if there is any stored in session
        // otherwise set default to null
        sessionUsername = userSession.getString(USERNAME, null);
        sessionUserType = userSession.getString(USER_TYPE, null);

        // checks if user is manager for load bookings function
        if (sessionUserType.equalsIgnoreCase("Manager")) {
            manager = true;
        } else {
            manager = false;
        }


        dataBaseHelper = new DataBaseHelper(this);

        // configure recycler view

        bookingsRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        loadBookings();

    }

    private void loadBookings() {
        // get pending bookings from database
        ArrayList<BookingModel> bookings = dataBaseHelper.getUsersBookings(sessionUsername);

        // if no bookings exist for date select display text view message to user and remove recycler view
        if (bookings.isEmpty()) {
            noBookings.setVisibility(View.VISIBLE);
            bookingsRecyclerView.setVisibility(View.GONE);
        } else {
            noBookings.setVisibility(View.GONE);
            bookingsRecyclerView.setVisibility(View.VISIBLE);


            if (bookingAdapter == null) {
                bookingAdapter = new BookingAdapter(bookings, new BookingAdapter.OnBookingClickListener() {

                    @Override
                    public void onBookingCancel(BookingModel booking) {
                        // cancel booking - change booking status in db
                        boolean confirmationSuccess = dataBaseHelper.cancelBooking(booking.getId());

                        if (confirmationSuccess) {
                            Toast.makeText(ViewOwnBookings.this, "Booking Cancelled", Toast.LENGTH_SHORT).show();
                            // refresh bookings load to removed updated booking
                            loadBookings();
                        } else {
                            Toast.makeText(ViewOwnBookings.this, "Error Cancelling Booking", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onBookingConfirm(BookingModel booking) {
                      // confirm booking
                        boolean confirmationSuccess = dataBaseHelper.confirmBooking(booking.getId());

                        if (confirmationSuccess) {
                            Toast.makeText(ViewOwnBookings.this, "Booking Confirmed", Toast.LENGTH_SHORT).show();
                            // refresh bookings load to removed updated booking
                            loadBookings();
                        } else {
                            Toast.makeText(ViewOwnBookings.this, "Error Confirming Bookings", Toast.LENGTH_SHORT).show();
                        }
                    }


                }, manager
                );

                bookingsRecyclerView.setAdapter(bookingAdapter);
            } else {
                // update existing adapter with new bookings
                bookingAdapter.updateBookings(bookings);
            }
        }

    }
}