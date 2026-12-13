package com.example.comp_2000_mobile_application.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.models.RoomModel;

import java.util.ArrayList;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private ArrayList<RoomModel> rooms;

    public RoomAdapter(ArrayList<RoomModel> rooms) {
        this.rooms = rooms;
    }


    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView roomName, roomType, roomCapacity;

        public RoomViewHolder(View itemView) {
            super(itemView);

            roomName = itemView.findViewById(R.id.roomName);
            roomType = itemView.findViewById(R.id.roomType);
            roomCapacity = itemView.findViewById(R.id.roomCapacity);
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

        holder.roomName.setText(room.getRoomName());
        holder.roomType.setText("Room type: " + room.getRoomType());
        holder.roomCapacity.setText(
                "Capacity: " + room.getRoomCapacity());

    }

    @Override
    public int getItemCount() {
        return rooms.size();
    }

}

