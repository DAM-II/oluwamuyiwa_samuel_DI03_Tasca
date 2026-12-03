package com.samuel.entrega_02.components;

import javax.swing.*;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DigitalClock extends JLabel implements Serializable {
    private boolean format24h = true;
    private boolean alarmEnabled = false;
    private int alarmHour = 0;
    private int alarmMinute = 0;
    private String alarmMessage = "";

    public DigitalClock(){
        updateTime();
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();
    }

    private void updateTime(){
        LocalTime currentTime = LocalTime.now();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern(format24h ? "HH:mm:ss" : "hh:mm:ss a");
        setText(currentTime.format(timeFormatter));
    }

    public boolean isFormat24h() {
        return format24h;
    }

    public void setFormat24h(boolean format24h) {
        this.format24h = format24h;
        updateTime();
    }

    public boolean isAlarmEnabled() {
        return alarmEnabled;
    }

    public void setAlarmEnabled(boolean alarmEnabled) {
        this.alarmEnabled = alarmEnabled;
    }

    public int getAlarmHour() {
        return alarmHour;
    }

    public void setAlarmHour(int alarmHour) {
        this.alarmHour = alarmHour;
    }

    public int getAlarmMinute() {
        return alarmMinute;
    }

    public void setAlarmMinute(int alarmMinute) {
        this.alarmMinute = alarmMinute;
    }

    public String getAlarmMessage() {
        return alarmMessage;
    }

    public void setAlarmMessage(String alarmMessage) {
        this.alarmMessage = alarmMessage;
    }
}
