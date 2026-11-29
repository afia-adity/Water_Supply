package com.example.project;

public class deviceInformation extends meterReaderRecord {
    private String deviceId;
    private String deviceModel;
    private String assignedMeterReaderId;
    private String deviceStatus;

    public deviceInformation(String deviceId, String deviceModel, String assignedMeterReaderId, String deviceAssignmentDate, String deviceStatus) {
        super(deviceAssignmentDate);
        this.deviceId = deviceId;
        this.deviceModel = deviceModel;
        this.assignedMeterReaderId = assignedMeterReaderId;
        this.deviceStatus = deviceStatus;
    }

    public String getDeviceId() { return deviceId; }
    public String getDeviceModel() { return deviceModel; }
    public String getAssignedMeterReaderId() { return assignedMeterReaderId; }
    public String getDeviceAssignmentDate() { return getDate(); }
    public String getDeviceStatus() { return deviceStatus; }

    public boolean isSame(deviceInformation other) {
        return deviceId.equals(other.getDeviceId()) && deviceModel.equals(other.getDeviceModel())
                && assignedMeterReaderId.equals(other.getAssignedMeterReaderId())
                && getDate().equals(other.getDate()) && deviceStatus.equals(other.getDeviceStatus());
    }

}
