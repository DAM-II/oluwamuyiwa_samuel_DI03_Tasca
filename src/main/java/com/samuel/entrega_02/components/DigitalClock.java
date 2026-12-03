package com.samuel.entrega_02.components;

import javax.swing.*;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DigitalClock extends JLabel implements Serializable {
    private boolean format24h = true;
    private boolean alarmEnabled = false;
    private int alarmHour = 0;
    private int alarmMinute = 0;
    private String alarmMessage = "";
    private final List<AlarmListener> listeners = new ArrayList<>();
    private boolean alarmTriggered = false;

    public DigitalClock(){
        updateTime();
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();
    }

    private void updateTime(){
        LocalTime currentTime = LocalTime.now();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern(format24h ? "HH:mm:ss" : "hh:mm:ss a");
        setText(currentTime.format(timeFormatter));

        if(alarmEnabled && currentTime.getHour() == alarmHour && currentTime.getMinute() == alarmMinute){
            if(!alarmTriggered){
                alarmTriggered = true;
                fireAlarmEvent();
            }
        } else{
            alarmTriggered = false;
        }
    }

    private void fireAlarmEvent(){
        AlarmEvent evt = new AlarmEvent(this, alarmMessage);
        listeners.forEach(l -> l.onAlarmTriggered(evt));
    }

    public void addAlarmListener(AlarmListener listener){
        listeners.add(listener);
    }

    public void removeAlarmListener(AlarmListener listener){
        listeners.remove(listener);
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
        alarmTriggered = false;
    }

    public int getAlarmHour() {
        return alarmHour;
    }

    public void setAlarmHour(int alarmHour) {
        this.alarmHour = alarmHour;
        alarmTriggered = false;
    }

    public int getAlarmMinute() {
        return alarmMinute;
    }

    public void setAlarmMinute(int alarmMinute) {
        this.alarmMinute = alarmMinute;
        alarmTriggered = false;
    }

    public String getAlarmMessage() {
        return alarmMessage;
    }

    public void setAlarmMessage(String alarmMessage) {
        this.alarmMessage = alarmMessage;
    }
}
