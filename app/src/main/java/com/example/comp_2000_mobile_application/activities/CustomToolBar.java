package com.example.comp_2000_mobile_application.activities;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.example.comp_2000_mobile_application.R;

public class CustomToolBar extends RelativeLayout {

    public CustomToolBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();

        ImageButton accountButton = findViewById(R.id.accountButton);

        accountButton.setOnClickListener(v -> {
            // initialize popup menu and giving reference to context
            PopupMenu popupMenu = new PopupMenu(this.getContext(), accountButton);

            // inflating popup menu from the menu xml file
            popupMenu.getMenuInflater().inflate(R.menu.account_button_menu, popupMenu.getMenu());

            // handling click item events
            popupMenu.setOnMenuItemClickListener(menuitem -> {
               int selectedOption = menuitem.getItemId();
               if (selectedOption == R.id.logOutBtn) {
                   Toast.makeText(this.getContext(), "Logging out...", Toast.LENGTH_SHORT).show();
                   Intent i = new Intent(this.getContext(), MainActivity.class);
                   getContext().startActivity(i);
               }
               return true;
            });

            //showing popup menu
            popupMenu.show();

        });
    }
}