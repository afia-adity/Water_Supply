package com.example.project;

public class monthlyReading extends meterReaderRecord {
    private String customerId;
    private String meterNumber;
    private int previousReading;
    private int currentReading;

    public monthlyReading(String customerId, String meterNumber, int previousReading, String readingDate, int currentReading) {
        super(readingDate);
        this.customerId = customerId;
        this.meterNumber = meterNumber;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
    }

    public String getCustomerId() { return customerId; }
    public String getMeterNumber() { return meterNumber; }
    public int getPreviousReading() { return previousReading; }
    public String getReadingDate() { return getDate(); }
    public int getCurrentReading() { return currentReading; }

    public int getWaterUsage() {
        return currentReading - previousReading;
    }

    public boolean isSame(monthlyReading other) {
        return customerId.equals(other.getCustomerId()) && meterNumber.equals(other.getMeterNumber())
                && getDate().equals(other.getDate());
    }
}
