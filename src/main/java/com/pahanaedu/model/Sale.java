package com.pahanaedu.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Sale implements Serializable {
    private String salesId;
    private String customerId;
    private LocalDate saleDate;
    private double totalAmount;
    
    public Sale() {}
    
    public Sale(String salesId, String customerId, LocalDate saleDate, double totalAmount) {
        this.salesId = salesId;
        this.customerId = customerId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
    }
    
    // Getters and Setters
    public String getSalesId() { return salesId; }
    public void setSalesId(String salesId) { this.salesId = salesId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public LocalDate getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDate saleDate) { this.saleDate = saleDate; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    @Override
    public String toString() {
        return salesId + "|" + customerId + "|" + saleDate + "|" + totalAmount;
    }

    public static Sale fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 4) {
            return new Sale(
                parts[0], // salesId
                parts[1], // customerId
                LocalDate.parse(parts[2]), // saleDate
                Double.parseDouble(parts[3]) // totalAmount
            );
        }
        return null;
    }
}
