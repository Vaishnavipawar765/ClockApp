package com.example.clockapp;







import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class TimerActivity extends AppCompatActivity {

    private NumberPicker hourPicker, minutePicker, secondPicker;
    private ImageButton startPauseButton;
    private TextView timerInfoTextView;

    private boolean isRunning = false;
    private CountDownTimer countDownTimer;
    private long totalTimeInMillis;

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        hourPicker = findViewById(R.id.hourPicker);
        minutePicker = findViewById(R.id.minutePicker);
        secondPicker = findViewById(R.id.secondPicker);
        startPauseButton = findViewById(R.id.startPauseButton);

        // Create timer info TextView programmatically
        timerInfoTextView = new TextView(this);
        timerInfoTextView.setTextColor(getResources().getColor(android.R.color.white));
        timerInfoTextView.setTextSize(18);
        timerInfoTextView.setGravity(Gravity.CENTER);
        timerInfoTextView.setPadding(0, 20, 0, 0);
        timerInfoTextView.setVisibility(View.GONE);

        RelativeLayout layout = findViewById(R.id.mainLayout);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        params.addRule(RelativeLayout.BELOW, R.id.startPauseButton);
        layout.addView(timerInfoTextView, params);

        timerInfoTextView.setOnLongClickListener(view -> {
            if (isRunning || totalTimeInMillis > 0) {
                showResetDialog();
            }
            return true;
        });

        // NumberPicker range
        hourPicker.setMinValue(0);
        hourPicker.setMaxValue(23);
        minutePicker.setMinValue(0);
        minutePicker.setMaxValue(59);
        secondPicker.setMinValue(0);
        secondPicker.setMaxValue(59);

        // Start/Pause Button Logic
        startPauseButton.setOnClickListener(v -> {
            if (!isRunning) {
                startTimer();
            } else {
                pauseTimer();
            }
        });

        // --- Bottom Navigation Logic ---
        bottomNavigationView = findViewById(R.id.bottomNavigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_timer); // Default selected

        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_alarm) {
                    startActivity(new Intent(TimerActivity.this, MainActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_worldclock) {
                    startActivity(new Intent(TimerActivity.this, WorldClockActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_stopwatch) {
                    startActivity(new Intent(TimerActivity.this, StopwatchActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_timer) {
                    return true;
                }

                return false;
            }
        });
    }

    private void startTimer() {
        int hours = hourPicker.getValue();
        int minutes = minutePicker.getValue();
        int seconds = secondPicker.getValue();

        totalTimeInMillis = (hours * 3600 + minutes * 60 + seconds) * 1000;

        if (totalTimeInMillis <= 0) {
            Toast.makeText(this, "Please set a valid time", Toast.LENGTH_SHORT).show();
            return;
        }

        timerInfoTextView.setVisibility(View.VISIBLE);
        timerInfoTextView.setText(String.format("Timer set for %02d:%02d:%02d (long press to delete)", hours, minutes, seconds));

        countDownTimer = new CountDownTimer(totalTimeInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                totalTimeInMillis = millisUntilFinished;

                int seconds = (int) (millisUntilFinished / 1000) % 60;
                int minutes = (int) ((millisUntilFinished / (1000 * 60)) % 60);
                int hours = (int) ((millisUntilFinished / (1000 * 60 * 60)));

                hourPicker.setValue(hours);
                minutePicker.setValue(minutes);
                secondPicker.setValue(seconds);
            }

            @Override
            public void onFinish() {
                isRunning = false;
                startPauseButton.setImageResource(R.drawable.ic_play);
                Toast.makeText(TimerActivity.this, "Timer finished!", Toast.LENGTH_SHORT).show();
                timerInfoTextView.setText("Timer finished");
            }
        }.start();

        isRunning = true;
        startPauseButton.setImageResource(R.drawable.ic_pause);

        hourPicker.setEnabled(false);
        minutePicker.setEnabled(false);
        secondPicker.setEnabled(false);
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isRunning = false;
        startPauseButton.setImageResource(R.drawable.ic_play);

        hourPicker.setEnabled(true);
        minutePicker.setEnabled(true);
        secondPicker.setEnabled(true);
    }

    private void showResetDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Timer");
        builder.setMessage("Do you want to delete the running timer?");
        builder.setPositiveButton("Yes", (dialog, which) -> resetTimer());
        builder.setNegativeButton("No", null);
        builder.show();
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isRunning = false;
        totalTimeInMillis = 0;
        startPauseButton.setImageResource(R.drawable.ic_play);
        timerInfoTextView.setVisibility(View.GONE);

        hourPicker.setEnabled(true);
        minutePicker.setEnabled(true);
        secondPicker.setEnabled(true);
        hourPicker.setValue(0);
        minutePicker.setValue(0);
        secondPicker.setValue(0);

        Toast.makeText(this, "Timer deleted", Toast.LENGTH_SHORT).show();
    }
}
