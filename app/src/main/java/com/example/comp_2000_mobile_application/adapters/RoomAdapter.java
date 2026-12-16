package com.example.comp_2000_mobile_application.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.models.RoomModel;

import java.util.ArrayList;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private ArrayList<RoomModel> rooms;

    private OnRoomClickListener listener;

    public RoomAdapter(ArrayList<RoomModel> rooms,
                       OnRoomClickListener listener) {
        this.rooms = rooms;
        this.listener = listener;
    }


    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView roomName, roomType, roomCapacity;

        Button selectRoom;

        public RoomViewHolder(View itemView) {
            super(itemView);

            roomName = itemView.findViewById(R.id.roomName);
            roomType = itemView.findViewById(R.id.roomType);
            roomCapacity = itemView.findViewById(R.id.roomCapacity);
            selectRoom = itemView.findViewById(R.id.viewRoomAvailabilityBtn);
        }
    }

    @Override
    public RoomViewHolder onCreateViewHolder(
            ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_room, parent, false);

        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            RoomViewHolder holder, int position) {

        RoomModel room = rooms.get(position);

        // changes text on room cards to rooms in database

        holder.roomName.setText(room.getRoomName());
        holder.roomType.setText("Room type: " + room.getRoomType());
        holder.roomCapacity.setText(
                "Capacity: " + room.getRoomCapacity());
        holder.itemView.setOnClickListener(v -> {
            listener.onRoomClick(rooms.get(position));
        });
        holder.selectRoom.setOnClickListener(v -> {
            listener.onRoomClick(rooms.get(position));
        });

    }

    @Override
    public int getItemCount() {
        return rooms.size();
    }

    public interface OnRoomClickListener {
        void onRoomClick(RoomModel room);
    }

}

