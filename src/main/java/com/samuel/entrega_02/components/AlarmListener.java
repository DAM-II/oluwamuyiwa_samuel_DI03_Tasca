package com.samuel.entrega_02.components;

import java.util.EventListener;

public interface AlarmListener extends EventListener {
    void onAlarmTriggered(AlarmEvent evt);
}
