package com.pahanaedu.model;

import java.io.Serializable;

public class Employee implements Serializable {
    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String address;
    private String position;
    
    public Employee() {}
    
    public Employee(String employeeId, String firstName, String lastName, String email, String phoneNumber, String address, String position) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.position = position;
    }
    
    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    @Override
    public String toString() {
        return employeeId + "|" + firstName + "|" + lastName + "|" + email + "|" + phoneNumber + "|" + address + "|" + position;
    }

    public static Employee fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 7) {
            return new Employee(
                parts[0], // employeeId
                parts[1], // firstName
                parts[2], // lastName
                parts[3], // email
                parts[4], // phoneNumber
                parts[5], // address
                parts[6]  // position
            );
        }
        return null;
    }
}
