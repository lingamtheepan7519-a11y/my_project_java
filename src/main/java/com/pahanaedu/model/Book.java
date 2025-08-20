package com.pahanaedu.model;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private double price;
    private String publisher;
    private int publisherYear;
    private int stockQuantity;

    public Book() {}

    public Book(String bookId, String title, String author, String category, double price, String publisher, int publisherYear, int stockQuantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.publisher = publisher;
        this.publisherYear = publisherYear;
        this.stockQuantity = stockQuantity;
    }

    // Getters and Setters
    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public int getPublisherYear() { return publisherYear; }
    public void setPublisherYear(int publisherYear) { this.publisherYear = publisherYear; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    @Override
    public String toString() {
        return bookId + "|" + title + "|" + author + "|" + category + "|" + price + "|" + publisher + "|" + publisherYear + "|" + stockQuantity;
    }

    public static Book fromString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 8) {
            return new Book(
                parts[0], // bookId
                parts[1], // title
                parts[2], // author
                parts[3], // category
                Double.parseDouble(parts[4]), // price
                parts[5], // publisher
                Integer.parseInt(parts[6]), // publisherYear
                Integer.parseInt(parts[7])  // stockQuantity
            );
        }
        return null;
    }
}
