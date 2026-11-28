package com.example.project;

public class repairVerification extends maintenanceRecord {
    private String problemId;
    private String pipelineId;
    private String repairVerificationResult;
    private String verificationRemarks;

    public repairVerification(String problemId, String pipelineId, String verificationDate, String repairVerificationResult, String verificationRemarks) {
        super(verificationDate);
        this.problemId = problemId;
        this.pipelineId = pipelineId;
        this.repairVerificationResult = repairVerificationResult;
        this.verificationRemarks = verificationRemarks;
    }

    public String getProblemId() { return problemId; }
    public String getPipelineId() { return pipelineId; }
    public String getVerificationDate() { return getDate(); }
    public String getRepairVerificationResult() { return repairVerificationResult; }
    public String getVerificationRemarks() { return verificationRemarks; }

    public boolean isSame(repairVerification other) {
        return problemId.equals(other.getProblemId()) && pipelineId.equals(other.getPipelineId())
                && getDate().equals(other.getDate()) && repairVerificationResult.equals(other.getRepairVerificationResult())
                && verificationRemarks.equals(other.getVerificationRemarks());
    }

}
