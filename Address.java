package com.OrderManagementSystem;

public class Address {

    int pinCode;
    String State;
    String FirstLine;


    public Address(int pinCode, String state, String firstLine) {
        this.pinCode = pinCode;
        State = state;
        FirstLine = firstLine;
    }


    public int getPinCode() {
        return pinCode;
    }


    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }


    public String getState() {
        return State;
    }


    public void setState(String state) {
        State = state;
    }


    public String getFirstLine() {
        return FirstLine;
    }


    public void setFirstLine(String firstLine) {
        FirstLine = firstLine;
    }



}
