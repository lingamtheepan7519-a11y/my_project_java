package com.pahanaedu.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Order implements Serializable {
    private String orderId;
    private String customerId;
    private LocalDate orderDate;
    private double totalAmount;
    private String status; // PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    
    public Order() {}
    
    public Order(String orderId, String customerId, LocalDate orderDate, double totalAmount, String status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
    }
    
    // Getters and Setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return orderId + "|" + customerId + "|" + orderDate + "|" + totalAmount + "|" + status;
    }

    public static Order fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 5) {
            return new Order(
                parts[0], // orderId
                parts[1], // customerId
                LocalDate.parse(parts[2]), // orderDate
                Double.parseDouble(parts[3]), // totalAmount
                parts[4]  // status
            );
        }
        return null;
    }
}
