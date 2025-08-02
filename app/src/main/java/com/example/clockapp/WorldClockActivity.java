package com.example.clockapp;



import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WorldClockActivity extends AppCompatActivity {

    private TextView currentTimeTextView;
    private TextView localDateTimeTextView;
    private Handler handler = new Handler();
    private Runnable timeUpdater;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_world_clock);

        currentTimeTextView = findViewById(R.id.currentTime);
        localDateTimeTextView = findViewById(R.id.localDateTime);

        // --- Bottom Navigation Logic ---
        bottomNavigationView = findViewById(R.id.bottomNavigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_worldclock); // Default selected

        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_alarm) {
                    startActivity(new Intent(WorldClockActivity.this, MainActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_worldclock) {
                    // Already There

                    return true;
                } else if (id == R.id.nav_stopwatch) {
                    startActivity(new Intent(WorldClockActivity.this, StopwatchActivity.class));
                    overridePendingTransition(0, 0);

                    return true;
                } else if (id == R.id.nav_timer) {
                    startActivity(new Intent(WorldClockActivity.this, TimerActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }

                return false;
            }
        });

        startClockUpdater();
    }

    private void startClockUpdater() {
        timeUpdater = new Runnable() {
            @Override
            public void run() {
                // Get current time and date
                Date now = new Date();
                SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm:ss a", Locale.getDefault());
                SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());

                String formattedTime = timeFormat.format(now);
                String formattedDate = dateFormat.format(now);

                // Set text
                currentTimeTextView.setText(formattedTime);
                localDateTimeTextView.setText("Local Time • " + formattedDate);

                handler.postDelayed(this, 1000); // update every second
            }
        };

        handler.post(timeUpdater);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(timeUpdater);
    }
}

