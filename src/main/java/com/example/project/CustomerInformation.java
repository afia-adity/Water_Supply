package com.example.project;

public class CustomerInformation {
    private int customerid;
    private String name;
    private int phoneNumber;
    private String address;

    public CustomerInformation(int customerid, String name, int phoneNumber, String address) {
        this.customerid = customerid;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public int getCustomerid() {
        return customerid;
    }

    public void setCustomerid(int customerid) {
        this.customerid = customerid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "CustomerInformation{" +
                "customerid=" + customerid +
                ", name='" + name + '\'' +
                ", phoneNumber=" + phoneNumber +
                ", address='" + address + '\'' +
                '}';
    }



}
