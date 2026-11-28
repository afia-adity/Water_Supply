package com.example.project;

public abstract class user {
    private String name;
    private String id;
    private String dob;

    public user(String name, String id, String dob) {
        this.name = name;
        this.id = id;
        this.dob = dob;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getDob() {
        return dob;
    }

    public abstract String getRole();
}
