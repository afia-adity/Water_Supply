package com.example.project;

public abstract class meterReaderRecord {
    private String date;
    public meterReaderRecord(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }
}
