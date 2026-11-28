package com.example.project;

public class workReport extends maintenanceRecord {
    private String endDate;
    private String maintenanceStatus;
    private String reportType;

    public workReport(String startDate, String endDate, String maintenanceStatus, String reportType) {
        super(startDate);
        this.endDate = endDate;
        this.maintenanceStatus = maintenanceStatus;
        this.reportType = reportType;
    }

    public String getStartDate() { return getDate(); }
    public String getEndDate() { return endDate; }
    public String getMaintenanceStatus() { return maintenanceStatus; }
    public String getReportType() { return reportType; }

    public boolean isSame(workReport other) {
        return getDate().equals(other.getDate()) && endDate.equals(other.getEndDate())
                && maintenanceStatus.equals(other.getMaintenanceStatus()) && reportType.equals(other.getReportType());
    }
}
