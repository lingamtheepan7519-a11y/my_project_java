package com.pahanaedu.model;

import java.io.Serializable;
import java.time.LocalDate;

public class SupplierOrder implements Serializable {
    private String supplierId;
    private String bookId;
    private LocalDate date;
    private int quantity;
    
    public SupplierOrder() {}
    
    public SupplierOrder(String supplierId, String bookId, LocalDate date, int quantity) {
        this.supplierId = supplierId;
        this.bookId = bookId;
        this.date = date;
        this.quantity = quantity;
    }
    
    // Getters and Setters
    public String getSupplierId() { return supplierId; }
    public void setSupplierId(String supplierId) { this.supplierId = supplierId; }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return supplierId + "|" + bookId + "|" + date + "|" + quantity;
    }

    public static SupplierOrder fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 4) {
            return new SupplierOrder(
                parts[0], // supplierId
                parts[1], // bookId
                LocalDate.parse(parts[2]), // date
                Integer.parseInt(parts[3]) // quantity
            );
        }
        return null;
    }
}
