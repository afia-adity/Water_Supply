package com.example.project;

public class inaccessibleVisit extends meterReaderRecord {
    private String customerId;
    private String meterNumber;
    private String reason;
    private String remarks;

    public inaccessibleVisit(String customerId, String meterNumber, String visitDate, String reason, String remarks) {
        super(visitDate);
        this.customerId = customerId;
        this.meterNumber = meterNumber;
        this.reason = reason;
        this.remarks = remarks;
    }

    public String getCustomerId() { return customerId; }
    public String getMeterNumber() { return meterNumber; }
    public String getVisitDate() { return getDate(); }
    public String getReason() { return reason; }
    public String getRemarks() { return remarks; }

    public boolean isSame(inaccessibleVisit other) {
        return customerId.equals(other.getCustomerId()) && meterNumber.equals(other.getMeterNumber())
                && getDate().equals(other.getDate()) && reason.equals(other.getReason())
                && remarks.equals(other.getRemarks());
    }
}
