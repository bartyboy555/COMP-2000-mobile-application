package com.example.comp_2000_mobile_application.activities.manager;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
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
import com.example.comp_2000_mobile_application.adapters.BookingAdapter;
import com.example.comp_2000_mobile_application.database.DataBaseHelper;
import com.example.comp_2000_mobile_application.models.BookingModel;

import java.util.ArrayList;
import java.util.Calendar;

public class ViewPendingBookings extends AppCompatActivity {


    public static final String USER_SESSION = "user_session";

    public static final String USERNAME = "username";

    public static final String USER_TYPE = "user_type";

    SharedPreferences userSession;

    private DatePickerDialog datePickerDialog;
    private Button dateButton;

    String selectedDate;

    RecyclerView bookingsRecyclerView;

    DataBaseHelper dataBaseHelper;

    BookingAdapter bookingAdapter;

    BookingModel bookingModel;

    TextView noPendingBookings;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.view_pending_bookings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // finding xml resources
        dateButton = findViewById(R.id.datePickerButton);
        bookingsRecyclerView = findViewById(R.id.bookingsRecyclerView);
        noPendingBookings = findViewById(R.id.textViewNoPendingBookings);

        Calendar today = Calendar.getInstance();

        // set selected date as todays date by default
        selectedDate = getDatabaseDate(
                today.get(Calendar.DAY_OF_MONTH),
                today.get(Calendar.MONTH) + 1,
                today.get(Calendar.YEAR)
        );

        dateButton.setText(getTodaysDate());

        dataBaseHelper = new DataBaseHelper(this);

        // configure recycler view

        bookingsRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // initialize date picker
        initDatePicker();

        // load pending bookings
        loadPendingBookings();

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

                // reload bookings for selected date
                loadPendingBookings();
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

    private void loadPendingBookings() {

        // get pending bookings from database
        ArrayList<BookingModel> bookings = dataBaseHelper.getPendingBookings(selectedDate);

        // if no bookings exist for date select display text view message to user and remove recycler view
        if (bookings.isEmpty()) {
            noPendingBookings.setVisibility(View.VISIBLE);
            bookingsRecyclerView.setVisibility(View.GONE);
        } else {
            noPendingBookings.setVisibility(View.GONE);
            bookingsRecyclerView.setVisibility(View.VISIBLE);


            if (bookingAdapter == null) {
                bookingAdapter = new BookingAdapter(bookings, new BookingAdapter.OnBookingClickListener() {

                    @Override
                    public void onBookingCancel(BookingModel booking) {
                        // cancel booking - change booking status in db
                        boolean confirmationSuccess = dataBaseHelper.cancelBooking(booking.getId());

                        if (confirmationSuccess) {
                            Toast.makeText(ViewPendingBookings.this, "Booking Cancelled", Toast.LENGTH_SHORT).show();
                            // refresh bookings load to removed updated booking
                            loadPendingBookings();
                        } else {
                            Toast.makeText(ViewPendingBookings.this, "Error Cancelling Booking", Toast.LENGTH_SHORT).show();
                        }


                    }

                    @Override
                    public void onBookingConfirm(BookingModel booking) {
                        // confirm booking
                        boolean confirmationSuccess = dataBaseHelper.confirmBooking(booking.getId());

                        if (confirmationSuccess) {
                            Toast.makeText(ViewPendingBookings.this, "Booking Confirmed", Toast.LENGTH_SHORT).show();
                            // refresh bookings load to removed updated booking
                            loadPendingBookings();
                        } else {
                            Toast.makeText(ViewPendingBookings.this, "Error Confirming Bookings", Toast.LENGTH_SHORT).show();
                        }
                    }

                });

                bookingsRecyclerView.setAdapter(bookingAdapter);
            } else {
                // update existing adapter with new bookings
                bookingAdapter.updateBookings(bookings);
            }
        }

    }

    public void openDatePicker(View view) {
        // opens date picker when button is clicked
        datePickerDialog.show();
    }

    private String getDatabaseDate(int day, int month, int year) {
        return String.format("%04d-%02d-%02d", year, month, day);
    }

}