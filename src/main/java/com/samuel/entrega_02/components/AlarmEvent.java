package com.samuel.entrega_02.components;

import java.util.EventObject;

public class AlarmEvent extends EventObject {
    private final String message;

    public AlarmEvent(Object source, String message) {
        super(source);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
