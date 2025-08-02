package com.example.clockapp;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AlarmRingActivity extends AppCompatActivity {
    @Override
    protected  void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm_ring);

        Button stopButton = findViewById(R.id.stopAlarmBtn);
        stopButton.setOnClickListener(v->{
            if (AlarmReceiver.mediaPlayer != null && AlarmReceiver.mediaPlayer.isPlaying()){
                AlarmReceiver.mediaPlayer.stop();
                AlarmReceiver.mediaPlayer.release();
                AlarmReceiver.mediaPlayer = null;
            }
            finish();
        });
    }
}
