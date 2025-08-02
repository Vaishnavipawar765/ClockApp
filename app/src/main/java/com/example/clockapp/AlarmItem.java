package com.example.clockapp;

public class AlarmItem {
    private String time;
    private boolean isOn;

    public AlarmItem(String time, boolean isOn) {
        this.time = time;
        this.isOn = isOn;
    }

    public String getTime() {
        return time;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }
}
