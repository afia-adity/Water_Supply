package com.example.project;

public class maintenanceSchedule extends maintenanceRecord{
    private String problemId;
    private String pipelineId;
    private String maintenanceLocation;
    private String maintenanceType;
    private String priority;

    public maintenanceSchedule(String problemId, String pipelineId, String maintenanceLocation, String maintenanceType, String scheduledDate, String priority) {
        super(scheduledDate);
        this.problemId = problemId;
        this.pipelineId = pipelineId;
        this.maintenanceLocation = maintenanceLocation;
        this.maintenanceType = maintenanceType;
        this.priority = priority;
    }

    public String getProblemId() { return problemId; }
    public String getPipelineId() { return pipelineId; }
    public String getMaintenanceLocation() { return maintenanceLocation; }
    public String getMaintenanceType() { return maintenanceType; }
    public String getScheduledDate() { return getDate(); }
    public String getPriority() { return priority; }

    public boolean isSame(maintenanceSchedule other) {
        return pipelineId.equals(other.getPipelineId()) && getDate().equals(other.getDate());
    }
}
