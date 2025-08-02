package com.example.clockapp;





import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class StopwatchActivity extends AppCompatActivity {

    private TextView stopwatchTime;
    private ImageButton startPauseButton;
    private boolean isRunning = false;
    private long startTime = 0L;
    private Handler handler = new Handler();
    private Runnable updateTimeRunnable;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stopwatch);

        stopwatchTime = findViewById(R.id.stopwatchTime);
        startPauseButton = findViewById(R.id.startPauseButton);

        updateTimeRunnable = new Runnable() {
            @Override
            public void run() {
                long elapsed = System.currentTimeMillis() - startTime;
                int minutes = (int) (elapsed / 60000);
                int seconds = (int) (elapsed / 1000) % 60;
                int milliseconds = (int) (elapsed % 1000) / 10;

                String timeFormatted = String.format("%02d:%02d.%02d", minutes, seconds, milliseconds);
                stopwatchTime.setText(timeFormatted);

                handler.postDelayed(this, 10);
            }
        };

        startPauseButton.setOnClickListener(view -> {
            if (isRunning) {
                handler.removeCallbacks(updateTimeRunnable);
                startPauseButton.setImageResource(R.drawable.ic_play);
            } else {
                startTime = System.currentTimeMillis() - getElapsedTime(); // Resume from last time
                handler.post(updateTimeRunnable);
                startPauseButton.setImageResource(R.drawable.ic_pause);
            }
            isRunning = !isRunning;
        });

        // 🧹 Long press to reset stopwatch
        stopwatchTime.setOnLongClickListener(view -> {
            showResetDialog();
            return true;
        });

        // --- Bottom Navigation Logic ---
        bottomNavigationView = findViewById(R.id.bottomNavigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_stopwatch);

        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_alarm) {
                    startActivity(new Intent(StopwatchActivity.this, MainActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_worldclock) {
                    startActivity(new Intent(StopwatchActivity.this, WorldClockActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_stopwatch) {
                    return true;
                } else if (id == R.id.nav_timer) {
                    startActivity(new Intent(StopwatchActivity.this, TimerActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }

                return false;
            }
        });
    }

    private void showResetDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Reset Stopwatch");
        builder.setMessage("Do you want to reset the stopwatch?");
        builder.setPositiveButton("Yes", (dialogInterface, i) -> resetStopwatch());
        builder.setNegativeButton("No", null);
        builder.show();
    }

    private void resetStopwatch() {
        handler.removeCallbacks(updateTimeRunnable);
        stopwatchTime.setText("00:00.00");
        isRunning = false;
        startTime = 0;
        startPauseButton.setImageResource(R.drawable.ic_play);
        Toast.makeText(this, "Stopwatch reset", Toast.LENGTH_SHORT).show();
    }

    private long getElapsedTime() {
        String[] parts = stopwatchTime.getText().toString().split("[:.]");
        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        int milliseconds = Integer.parseInt(parts[2]);
        return (minutes * 60000L) + (seconds * 1000L) + (milliseconds * 10L);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateTimeRunnable);
    }
}
