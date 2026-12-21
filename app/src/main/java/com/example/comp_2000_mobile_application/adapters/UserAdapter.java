package com.example.comp_2000_mobile_application.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp_2000_mobile_application.R;
import com.example.comp_2000_mobile_application.models.UserModel;

import java.util.ArrayList;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private ArrayList<UserModel> users;

    private OnUserClickListener listener;

    public UserAdapter(ArrayList<UserModel> users, OnUserClickListener listener) {
        this.users = users;
        this.listener = listener;
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {

        TextView username, fullName, email, contact, userType;

        Button makeUserManager, deleteUser;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);

            username = itemView.findViewById(R.id.textViewUserName);
            fullName = itemView.findViewById(R.id.textViewFullName);
            email = itemView.findViewById(R.id.textViewEmail);
            contact = itemView.findViewById(R.id.textViewContact);
            userType = itemView.findViewById(R.id.textViewUserType);
            makeUserManager = itemView.findViewById(R.id.setManagerBtn);
            deleteUser = itemView.findViewById(R.id.deleteUserBtn);
        }
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);

        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {

        UserModel user = users.get(position);

        holder.username.setText("Username: " + user.getUserName());

        holder.fullName.setText(
                user.getFirstName() + " " + user.getLastName()
        );

        holder.email.setText("Email: " + user.getEmail());

        holder.contact.setText("Contact: " + user.getContact());

        holder.userType.setText("Role: " + user.getUserType());

        // if user already manager remove make manager button
        if (user.getUserType().equalsIgnoreCase("Manager")) {
            holder.makeUserManager.setVisibility(View.GONE);
        } else {
            holder.makeUserManager.setVisibility(View.VISIBLE);
        }
        holder.makeUserManager.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUserSetManager(user);
            }
        });

        holder.deleteUser.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUserDelete(user);
            }
        }
        );




    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    public void updateUsers(ArrayList<UserModel> newUsers) {
        this.users = newUsers;
        notifyDataSetChanged();
    }

    public interface OnUserClickListener {
        void onUserSetManager(UserModel user);
        void onUserDelete(UserModel user);
    }
}