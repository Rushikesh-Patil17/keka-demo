package com.example.keka.model.entity;

public enum Severity {

    INFO("INFO"),
    WARNING("WARNING"),
    CRITICAL("CRITICAL");

    String value;

    Severity(String value) {
        this.value = value;
    }

}
