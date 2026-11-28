package com.example.project;

public class progressUpdate extends maintenanceRecord {
    private String problemId;
    private String pipelineId;
    private String currentWorkStatus;
    private String progressRemarks;

    public progressUpdate(String problemId, String pipelineId, String currentWorkStatus, String updateDate, String progressRemarks) {
        super(updateDate);
        this.problemId = problemId;
        this.pipelineId = pipelineId;
        this.currentWorkStatus = currentWorkStatus;
        this.progressRemarks = progressRemarks;
    }

    public String getProblemId() { return problemId; }
    public String getPipelineId() { return pipelineId; }
    public String getCurrentWorkStatus() { return currentWorkStatus; }
    public String getUpdateDate() { return getDate(); }
    public String getProgressRemarks() { return progressRemarks; }

    public boolean isSame(progressUpdate other) {
        return problemId.equals(other.getProblemId()) && pipelineId.equals(other.getPipelineId())
                && currentWorkStatus.equals(other.getCurrentWorkStatus()) && getDate().equals(other.getDate())
                && progressRemarks.equals(other.getProgressRemarks());
    }
}


