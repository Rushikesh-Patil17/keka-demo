package com.example.keka.model.entity;

public enum IncidentStatus {

    TRIGGERED("TRIGGERED"),
    NOTIFIED("NOTIFIED"),
    RESOLVED("RESOLVED");

    String value;

    IncidentStatus(String value) {
        this.value = value;
    }
}
