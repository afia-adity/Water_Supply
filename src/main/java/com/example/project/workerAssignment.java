package com.example.project;

public class workerAssignment extends maintenanceRecord{
    private String problemId;
    private String workerId;
    private String workerName;
    private String workRole;

    public workerAssignment(String problemId, String workerId, String workerName, String workRole, String assignmentDate) {
        super(assignmentDate);
        this.problemId = problemId;
        this.workerId = workerId;
        this.workerName = workerName;
        this.workRole = workRole;
    }

    public String getProblemId() { return problemId; }
    public String getWorkerId() { return workerId; }
    public String getWorkerName() { return workerName; }
    public String getWorkRole() { return workRole; }
    public String getAssignmentDate() { return getDate(); }

    public boolean isSame(workerAssignment other) {
        return workerId.equals(other.getWorkerId()) && getDate().equals(other.getDate());
    }
}
