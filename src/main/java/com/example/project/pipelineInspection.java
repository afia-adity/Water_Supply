package com.example.project;

public class pipelineInspection  extends maintenanceRecord {
    private String pipelineId;
    private String inspectionLocation;
    private String infrastructureCondition;
    private String inspectionResult;
    private String inspectionRemarks;

    public pipelineInspection(String pipelineId, String inspectionLocation, String inspectionDate, String infrastructureCondition, String inspectionResult, String inspectionRemarks) {
        super(inspectionDate);
        this.pipelineId = pipelineId;
        this.inspectionLocation = inspectionLocation;
        this.infrastructureCondition = infrastructureCondition;
        this.inspectionResult = inspectionResult;
        this.inspectionRemarks = inspectionRemarks;
    }

    public String getPipelineId() { return pipelineId; }
    public String getInspectionLocation() { return inspectionLocation; }
    public String getInspectionDate() { return getDate(); }
    public String getInfrastructureCondition() { return infrastructureCondition; }
    public String getInspectionResult() { return inspectionResult; }
    public String getInspectionRemarks() { return inspectionRemarks; }

    public boolean isSame(pipelineInspection other) {
        return pipelineId.equals(other.getPipelineId()) && inspectionLocation.equals(other.getInspectionLocation())
                && getDate().equals(other.getDate()) && infrastructureCondition.equals(other.getInfrastructureCondition())
                && inspectionResult.equals(other.getInspectionResult()) && inspectionRemarks.equals(other.getInspectionRemarks());
    }
}
