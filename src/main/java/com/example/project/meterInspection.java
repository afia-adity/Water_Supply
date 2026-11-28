package com.example.project;

public class meterInspection extends meterReaderRecord{
    private String customerId;
    private String meterNumber;
    private String remarks;
    private String meterCondition;

    public meterInspection(String customerId, String meterNumber, String inspectionDate, String remarks, String meterCondition) {
        super(inspectionDate);
        this.customerId = customerId;
        this.meterNumber = meterNumber;
        this.remarks = remarks;
        this.meterCondition = meterCondition;
    }

    public String getCustomerId() { return customerId; }
    public String getMeterNumber() { return meterNumber; }
    public String getInspectionDate() { return getDate(); }
    public String getRemarks() { return remarks; }
    public String getMeterCondition() { return meterCondition; }

    public boolean isSame(meterInspection other) {
        return customerId.equals(other.getCustomerId()) && meterNumber.equals(other.getMeterNumber())
                && getDate().equals(other.getDate()) && remarks.equals(other.getRemarks())
                && meterCondition.equals(other.getMeterCondition());
    }
}
