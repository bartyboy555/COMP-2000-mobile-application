package com.example.comp_2000_mobile_application.activities;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.example.comp_2000_mobile_application.R;

public class CustomToolBar extends RelativeLayout {

    public static final String USER_SESSION = "user_session";

    public static final String USERNAME = "username";

    public static final String USER_TYPE = "user_type";

    SharedPreferences sharedPreferences;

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
                   // calling shared preferences and editor
                   sharedPreferences = getContext().getSharedPreferences(USER_SESSION, Context.MODE_PRIVATE);
                   SharedPreferences.Editor editor = sharedPreferences.edit();

                   // clearing data from user session
                    editor.remove(USERNAME).apply();
                    editor.remove(USER_TYPE).apply();
                   // displays logging out message
                   Toast.makeText(this.getContext(), "Logging out...", Toast.LENGTH_SHORT).show();
                   // sends user to log in page
                   Intent i = new Intent(this.getContext(), MainActivity.class);
                   getContext().startActivity(i);
               }else if (selectedOption == R.id.accountSettingsBtn) {
                   Toast.makeText(this.getContext(), "No Account settings added yet", Toast.LENGTH_SHORT).show();
               }
               return true;
            });

            //showing popup menu
            popupMenu.show();

        });
    }
}