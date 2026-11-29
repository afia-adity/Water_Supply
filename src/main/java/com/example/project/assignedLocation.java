package com.example.project;

public class assignedLocation extends meterReaderRecord{
    private String locationId;
    private String location;
    private String visitorName;

    public assignedLocation(String locationId, String location, String visitorName, String date) {
        super(date);
        this.locationId = locationId;
        this.location = location;
        this.visitorName = visitorName;
    }

    public String getLocationId() { return locationId; }
    public String getLocation() { return location; }
    public String getVisitorName() { return visitorName; }

    public boolean isSame(assignedLocation other) {
        return locationId.equals(other.getLocationId()) && location.equals(other.getLocation())
                && visitorName.equals(other.getVisitorName()) && getDate().equals(other.getDate());
    }
}
