package com.example.delo_z_meniji;

import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        setTitle(R.string.menu_settings);

        Switch switchDarkMode = findViewById(R.id.switchDarkMode);
        Switch switchNotifications = findViewById(R.id.switchNotifications);

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(this, "Temni način: " + (isChecked ? "Vklopljen" : "Izklopljen"), Toast.LENGTH_SHORT).show();
        });

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(this, "Obvestila: " + (isChecked ? "Vklopljena" : "Izklopljena"), Toast.LENGTH_SHORT).show();
        });
    }
}
