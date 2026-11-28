package com.example.project;

public class maintenance_Officer extends user {
    private String department;

    public maintenance_Officer(String name, String id, String dob, String department) {
        super(name, id, dob);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public String getRole() {
        return "Maintenance Officer";
    }

}
