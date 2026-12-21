package com.example.comp_2000_mobile_application.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.models.BookingModel;


import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {
    private ArrayList<BookingModel> bookings;

    private OnBookingClickListener listener;

    private boolean managerMode;


    public BookingAdapter(ArrayList<BookingModel> bookings, OnBookingClickListener listener, boolean managerMode) {
        this.bookings = bookings;
        this.listener = listener;
        this.managerMode = managerMode;
    }


    public static class BookingViewHolder extends RecyclerView.ViewHolder {

        TextView roomTitle, timeSlotStartTime, timeSlotEndTime, bookingDate, username, status;

        Button cancelBookingBtn, confirmBookingBtn;

        public BookingViewHolder(View itemView) {
            super(itemView);

            roomTitle = itemView.findViewById(R.id.textViewRoomName);
            timeSlotStartTime = itemView.findViewById(R.id.textViewTimeSlotStartTime);
            timeSlotEndTime = itemView.findViewById(R.id.textViewTimeSlotEndTime);
            bookingDate = itemView.findViewById(R.id.textViewDateBooked);
            username = itemView.findViewById(R.id.textViewBookedByUser);
            status = itemView.findViewById(R.id.textViewBookingStatus);
            cancelBookingBtn = itemView.findViewById(R.id.cancelPendingBookingBtn);
            confirmBookingBtn = itemView.findViewById(R.id.confirmPendingBookingBtn);
        }
    }


    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);

        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {

        BookingModel booking = bookings.get(position);


        // changes booking cards using bookingmodel passed with db table data

        holder.roomTitle.setText("Room Name: " + booking.getRoomName());
        holder.timeSlotEndTime.setText("Start time: " + booking.getStartTime());
        holder.timeSlotStartTime.setText("End Time: " + booking.getEndTime());
        holder.bookingDate.setText("Booking date: " + booking.getBookingDate());
        holder.username.setText("Booked by user: " + booking.getBookingUsername());
        holder.status.setText(("Booking Status: " + booking.getBookingStatus()));

        // remove cancel button if booking is already cancelled
        if (booking.getBookingStatus().equalsIgnoreCase("CANCELLED")) {
            holder.cancelBookingBtn.setVisibility(View.GONE);
        } else {
            holder.cancelBookingBtn.setVisibility(View.VISIBLE);
        }

        holder.cancelBookingBtn.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBookingCancel(booking);

            }
        });

        if (managerMode && booking.getBookingStatus().equalsIgnoreCase("PENDING")) {

            // set confirm button visible if user is a manager
            holder.confirmBookingBtn.setVisibility(View.VISIBLE);

            holder.confirmBookingBtn.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onBookingConfirm(booking);
                }
            });
        } else {
            // remove confirm button if user is employee
            holder.confirmBookingBtn.setVisibility(View.GONE);
        }

    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    public interface OnBookingClickListener {
        void onBookingCancel(BookingModel booking);
        void onBookingConfirm(BookingModel booking);
    }

    public void updateBookings(ArrayList<BookingModel> newBookings) {

        this.bookings = newBookings;

        notifyDataSetChanged();
    }

}
