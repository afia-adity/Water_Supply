package com.example.project;

public class meter_Reader extends user {
        private String assignedArea;

        public meter_Reader(String name, String id, String dob, String assignedArea) {
            super(name, id, dob);
            this.assignedArea = assignedArea;
        }

        public String getAssignedArea() {
            return assignedArea;
        }

        public String getRole() {
            return "Meter Reader";
        }
}
