package com.pahanaedu.model;

import java.io.Serializable;

public class Supplier implements Serializable {
    private String supplierId;
    private String name;
    private String supplierPhoneNumber;
    private String supplierEmail;
    private String address;
    
    public Supplier() {}
    
    public Supplier(String supplierId, String name, String supplierPhoneNumber, String supplierEmail, String address) {
        this.supplierId = supplierId;
        this.name = name;
        this.supplierPhoneNumber = supplierPhoneNumber;
        this.supplierEmail = supplierEmail;
        this.address = address;
    }
    
    // Getters and Setters
    public String getSupplierId() { return supplierId; }
    public void setSupplierId(String supplierId) { this.supplierId = supplierId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSupplierPhoneNumber() { return supplierPhoneNumber; }
    public void setSupplierPhoneNumber(String supplierPhoneNumber) { this.supplierPhoneNumber = supplierPhoneNumber; }

    public String getSupplierEmail() { return supplierEmail; }
    public void setSupplierEmail(String supplierEmail) { this.supplierEmail = supplierEmail; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return supplierId + "|" + name + "|" + supplierPhoneNumber + "|" + supplierEmail + "|" + address;
    }

    public static Supplier fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 5) {
            return new Supplier(
                parts[0], // supplierId
                parts[1], // name
                parts[2], // supplierPhoneNumber
                parts[3], // supplierEmail
                parts[4]  // address
            );
        }
        return null;
    }
}
