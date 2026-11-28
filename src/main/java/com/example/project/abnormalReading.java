package com.example.project;

public class abnormalReading extends meterReaderRecord{
    private String customerId;
    private String meterNumber;
    private int recordedReading;
    private String abnormalityType;

    public abnormalReading(String customerId, String meterNumber, int recordedReading, String abnormalityType, String readingDate) {
        super(readingDate);
        this.customerId = customerId;
        this.meterNumber = meterNumber;
        this.recordedReading = recordedReading;
        this.abnormalityType = abnormalityType;
    }

    public String getCustomerId() { return customerId; }
    public String getMeterNumber() { return meterNumber; }
    public int getRecordedReading() { return recordedReading; }
    public String getAbnormalityType() { return abnormalityType; }
    public String getReadingDate() { return getDate(); }

    public boolean isSame(abnormalReading other) {
        return customerId.equals(other.getCustomerId()) && meterNumber.equals(other.getMeterNumber())
                && recordedReading == other.getRecordedReading() && abnormalityType.equals(other.getAbnormalityType())
                && getDate().equals(other.getDate());
    }
}
