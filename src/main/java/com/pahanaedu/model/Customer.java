package com.pahanaedu.model;

import java.io.Serializable;

public class Customer implements Serializable {
    private String customerId;
    private String firstName;
    private String email;
    private String phoneNumber;
    private String address;
    
    public Customer() {}
    
    public Customer(String customerId, String firstName, String email, String phoneNumber, String address) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
    
    // Getters and Setters
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return customerId + "|" + firstName + "|" + email + "|" + phoneNumber + "|" + address;
    }

    public static Customer fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 5) {
            return new Customer(
                parts[0], // customerId
                parts[1], // firstName
                parts[2], // email
                parts[3], // phoneNumber
                parts[4]  // address
            );
        }
        return null;
    }
}
