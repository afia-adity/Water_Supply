package com.example.project;

public class newMeter extends meterReaderRecord {
    private String customerId;
    private String meterNumber;
    private String meterType;

    public newMeter(String customerId, String meterNumber, String installationDate, String meterType) {
        super(installationDate);
        this.customerId = customerId;
        this.meterNumber = meterNumber;
        this.meterType = meterType;
    }

    public String getCustomerId() { return customerId; }
    public String getMeterNumber() { return meterNumber; }
    public String getInstallationDate() { return getDate(); }
    public String getMeterType() { return meterType; }

    public boolean isSame(newMeter other) {
        return customerId.equals(other.getCustomerId()) && meterNumber.equals(other.getMeterNumber());
    }
}
