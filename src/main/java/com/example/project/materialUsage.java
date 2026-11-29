package com.example.project;

public class materialUsage extends maintenanceRecord{
    private String problemId;
    private String materialId;
    private String materialName;
    private int quantityUsed;
    private String usageRemarks;

    public materialUsage(String problemId, String materialId, String materialName, int quantityUsed, String usageDate, String usageRemarks) {
        super(usageDate);
        this.problemId = problemId;
        this.materialId = materialId;
        this.materialName = materialName;
        this.quantityUsed = quantityUsed;
        this.usageRemarks = usageRemarks;
    }

    public String getProblemId() { return problemId; }
    public String getMaterialId() { return materialId; }
    public String getMaterialName() { return materialName; }
    public int getQuantityUsed() { return quantityUsed; }
    public String getUsageDate() { return getDate(); }
    public String getUsageRemarks() { return usageRemarks; }

    public boolean isSame(materialUsage other) {
        return problemId.equals(other.getProblemId()) && materialId.equals(other.getMaterialId())
                && materialName.equals(other.getMaterialName()) && quantityUsed == other.getQuantityUsed()
                && getDate().equals(other.getDate()) && usageRemarks.equals(other.getUsageRemarks());
    }
}
