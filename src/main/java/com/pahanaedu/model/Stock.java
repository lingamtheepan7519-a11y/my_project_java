package com.pahanaedu.model;

import java.io.Serializable;

public class Stock implements Serializable {
    private String bookId;
    private int quantity;
    
    public Stock() {}
    
    public Stock(String bookId, int quantity) {
        this.bookId = bookId;
        this.quantity = quantity;
    }
    
    // Getters and Setters
    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return bookId + "|" + quantity;
    }

    public static Stock fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 2) {
            return new Stock(
                parts[0], // bookId
                Integer.parseInt(parts[1]) // quantity
            );
        }
        return null;
    }
}
