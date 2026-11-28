package com.example.project;

public class dailyActivity extends meterReaderRecord{
    private String areaVisited;
    private int totalMetersVisited;
    private int totalReadingsCollected;

    public dailyActivity(String activityDate, String areaVisited, int totalMetersVisited, int totalReadingsCollected) {
        super(activityDate);
        this.areaVisited = areaVisited;
        this.totalMetersVisited = totalMetersVisited;
        this.totalReadingsCollected = totalReadingsCollected;
    }

    public String getActivityDate() { return getDate(); }
    public String getAreaVisited() { return areaVisited; }
    public int getTotalMetersVisited() { return totalMetersVisited; }
    public int getTotalReadingsCollected() { return totalReadingsCollected; }

    public boolean isSame(dailyActivity other) {
        return getDate().equals(other.getDate()) && areaVisited.equals(other.getAreaVisited())
                && totalMetersVisited == other.getTotalMetersVisited()
                && totalReadingsCollected == other.getTotalReadingsCollected();
    }
}
