package com.example.project;

public class maintenanceProblem extends maintenanceRecord{
    private String problemId;
    private String pipelineId;
    private String location;
    private String description;
    private String problemType;

    public maintenanceProblem(String problemId, String pipelineId, String location, String description, String problemType, String reportDate) {
        super(reportDate);
        this.problemId = problemId;
        this.pipelineId = pipelineId;
        this.location = location;
        this.description = description;
        this.problemType = problemType;
    }

    public String getProblemId() { return problemId; }
    public String getPipelineId() { return pipelineId; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public String getProblemType() { return problemType; }
    public String getReportDate() { return getDate(); }

    public boolean isSame(maintenanceProblem other) {
        return problemId.equals(other.getProblemId());
    }
}
