package com.example.project;

public class CustomerAccount {

    private int customerID;
    private String customerName;
    private String meterNumber;
    private String address;
    private int contactNumber;
    private String accountStatus;
    private double currentBalance;

    public CustomerAccount(int customerID, String customerName, String meterNumber, String address, int contactNumber, String accountStatus, double currentBalance) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.meterNumber = meterNumber;
        this.address = address;
        this.contactNumber = contactNumber;
        this.accountStatus = accountStatus;
        this.currentBalance = currentBalance;
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMeterNumber() {
        return meterNumber;
    }

    public void setMeterNumber(String meterNumber) {
        this.meterNumber = meterNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(int contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(double currentBalance) {
        this.currentBalance = currentBalance;
    }

    @Override
    public String toString() {
        return "CustomerAccount{" +
                "customerID=" + customerID +
                ", customerName='" + customerName + '\'' +
                ", meterNumber='" + meterNumber + '\'' +
                ", address='" + address + '\'' +
                ", contactNumber=" + contactNumber +
                ", accountStatus='" + accountStatus + '\'' +
                ", currentBalance=" + currentBalance +
                '}';
    }

}
