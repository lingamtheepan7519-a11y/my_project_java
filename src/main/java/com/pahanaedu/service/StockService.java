package com.pahanaedu.service;

import com.pahanaedu.model.Stock;
import com.pahanaedu.model.Book;
import java.util.*;
import java.io.*;

public class StockService {
    private static final String STOCK_FILE = "stock.txt";
    private static StockService instance;
    private Map<String, Stock> stock;
    private BookService bookService;
    
    private StockService() {
        this.stock = new HashMap<>();
        this.bookService = BookService.getInstance();
        loadStock();
        initializeStock();
    }
    
    public static StockService getInstance() {
        if (instance == null) {
            instance = new StockService();
        }
        return instance;
    }
    
    public boolean updateStock(String bookId, int quantity) {
        Book book = bookService.getBookById(bookId);
        if (book == null) {
            return false;
        }
        
        Stock stockItem = stock.get(bookId);
        if (stockItem == null) {
            stockItem = new Stock(bookId, 0);
        }
        
        stockItem.setQuantity(stockItem.getQuantity() + quantity);
        stock.put(bookId, stockItem);
        
        // Update book stock quantity
        book.setStockQuantity(stockItem.getQuantity());
        bookService.updateBook(book);
        
        saveStock();
        return true;
    }
    
    public boolean decreaseStock(String bookId, int quantity) {
        Stock stockItem = stock.get(bookId);
        if (stockItem == null || stockItem.getQuantity() < quantity) {
            return false; // Insufficient stock
        }
        
        stockItem.setQuantity(stockItem.getQuantity() - quantity);
        stock.put(bookId, stockItem);
        
        // Update book stock quantity
        Book book = bookService.getBookById(bookId);
        if (book != null) {
            book.setStockQuantity(stockItem.getQuantity());
            bookService.updateBook(book);
        }
        
        saveStock();
        return true;
    }
    
    public Stock getStock(String bookId) {
        return stock.get(bookId);
    }
    
    public List<Stock> getAllStock() {
        return new ArrayList<>(stock.values());
    }
    
    public int getStockQuantity(String bookId) {
        Stock stockItem = stock.get(bookId);
        return stockItem != null ? stockItem.getQuantity() : 0;
    }
    
    private void initializeStock() {
        // Initialize stock for all existing books
        List<Book> books = bookService.getAllBooks();
        for (Book book : books) {
            if (!stock.containsKey(book.getBookId())) {
                stock.put(book.getBookId(), new Stock(book.getBookId(), book.getStockQuantity()));
            }
        }
        saveStock();
    }
    
    private void loadStock() {
        try (BufferedReader reader = new BufferedReader(new FileReader(STOCK_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Stock stockItem = Stock.fromString(line);
                if (stockItem != null) {
                    stock.put(stockItem.getBookId(), stockItem);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }
    
    private void saveStock() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(STOCK_FILE))) {
            for (Stock stockItem : stock.values()) {
                writer.println(stockItem.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
