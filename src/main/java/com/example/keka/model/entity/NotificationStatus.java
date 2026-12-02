package com.example.keka.model.entity;

public enum NotificationStatus {

    // SENT | FAILED | SKIPPED

    SENT("SENT"),
    FAILED("FAILED"),
    SKIPPED("SKIPPED");

    String value;

    NotificationStatus(String value) {
        this.value = value;
    }
}
