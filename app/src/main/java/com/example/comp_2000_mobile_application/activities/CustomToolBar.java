package com.example.comp_2000_mobile_application.activities;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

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
            Toast.makeText(
                    getContext(),
                    "Account button clicked",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}