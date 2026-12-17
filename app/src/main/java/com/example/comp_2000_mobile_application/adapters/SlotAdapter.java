package com.example.comp_2000_mobile_application.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.models.BookingSlotModel;


import java.util.ArrayList;

public class SlotAdapter extends RecyclerView.Adapter<SlotAdapter.SlotViewHolder> {

    private ArrayList<BookingSlotModel> slots;
    private OnSlotClickListener listener;



    public SlotAdapter(ArrayList<BookingSlotModel> slots, OnSlotClickListener listener) {
        this.slots = slots;
        this.listener = listener;

    }


    public static class SlotViewHolder extends RecyclerView.ViewHolder {
        TextView timeSlotStartTime, timeSlotEndTime, availability;

        Button selectTime;

        public SlotViewHolder(View itemView) {
            super(itemView);

            timeSlotStartTime = itemView.findViewById(R.id.textViewTimeSlotStartTime);
            timeSlotEndTime = itemView.findViewById(R.id.textViewTimeSlotEndTime);
            availability = itemView.findViewById(R.id.textViewSlotAvailability);
            selectTime = itemView.findViewById(R.id.bookTimeSlotBtn);
        }
    }

    @NonNull
    @Override
    public SlotViewHolder onCreateViewHolder(@NonNull
            ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_time_slot, parent, false);

        return new SlotViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SlotViewHolder holder, int position) {

        BookingSlotModel slot = slots.get(position);

        // changes text on slot cards from database

        holder.timeSlotStartTime.setText("Start time: " + slot.getStartTime());
        holder.timeSlotEndTime.setText("End time: " + slot.getEndTime());

        // changes view if time slot if available or not
        if (slot.isAvailable()) {
            holder.availability.setText("Available");
            holder.selectTime.setEnabled(true);
        } else {
            holder.availability.setText("Unavailable");
            holder.selectTime.setEnabled(false);
            holder.selectTime.setText(("Booked"));
        }

        holder.selectTime.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSlotClick(slot);
            }
        });

    }

    @Override
    public int getItemCount() {
        return slots.size();
    }

    public interface OnSlotClickListener {
        void onSlotClick(BookingSlotModel slot);
    }

    public void updateSlots(ArrayList<BookingSlotModel> newSlots) {

        this.slots = newSlots;

        notifyDataSetChanged();
    }


}