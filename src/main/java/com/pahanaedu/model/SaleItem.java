package com.pahanaedu.model;

import java.io.Serializable;

public class SaleItem implements Serializable {
    private String salesItemId;
    private String saleId;
    private String bookId;
    private int quantity;
    private double priceAtSale;
    
    public SaleItem() {}
    
    public SaleItem(String salesItemId, String saleId, String bookId, int quantity, double priceAtSale) {
        this.salesItemId = salesItemId;
        this.saleId = saleId;
        this.bookId = bookId;
        this.quantity = quantity;
        this.priceAtSale = priceAtSale;
    }
    
    // Getters and Setters
    public String getSalesItemId() { return salesItemId; }
    public void setSalesItemId(String salesItemId) { this.salesItemId = salesItemId; }

    public String getSaleId() { return saleId; }
    public void setSaleId(String saleId) { this.saleId = saleId; }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPriceAtSale() { return priceAtSale; }
    public void setPriceAtSale(double priceAtSale) { this.priceAtSale = priceAtSale; }

    @Override
    public String toString() {
        return salesItemId + "|" + saleId + "|" + bookId + "|" + quantity + "|" + priceAtSale;
    }

    public static SaleItem fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 5) {
            return new SaleItem(
                parts[0], // salesItemId
                parts[1], // saleId
                parts[2], // bookId
                Integer.parseInt(parts[3]), // quantity
                Double.parseDouble(parts[4]) // priceAtSale
            );
        }
        return null;
    }
}
