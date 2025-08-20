package com.pahanaedu.service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Stock;
import com.pahanaedu.util.DatabaseManager;

public class StockServiceMySQL {
    private static StockServiceMySQL instance;
    private DatabaseManager dbManager;

    private StockServiceMySQL() {
        this.dbManager = DatabaseManager.getInstance();
    }

    public static StockServiceMySQL getInstance() {
        if (instance == null) {
            instance = new StockServiceMySQL();
        }
        return instance;
    }

    public boolean createStock(Stock stock) {
        String sql = "INSERT INTO stock (book_id, quantity) VALUES (?, ?) ON DUPLICATE KEY UPDATE quantity = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, stock.getBookId());
            stmt.setInt(2, stock.getQuantity());
            stmt.setInt(3, stock.getQuantity());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Stock getStock(String bookId) {
        String sql = "SELECT book_id, quantity FROM stock WHERE book_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Stock(
                        rs.getString("book_id"),
                        rs.getInt("quantity")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Stock> getAllStock() {
        List<Stock> stockList = new ArrayList<>();
        String sql = "SELECT book_id, quantity FROM stock ORDER BY book_id";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            System.out.println("getAllStock - Executing query: " + sql);
            int count = 0;
            while (rs.next()) {
                count++;
                String bookId = rs.getString("book_id");
                int quantity = rs.getInt("quantity");
                
                System.out.println("getAllStock - Found stock: Book=" + bookId + ", Qty=" + quantity);
                
                Stock stock = new Stock(
                    bookId,
                    quantity
                );
                stockList.add(stock);
            }
            System.out.println("getAllStock - Total stock items found: " + count);
        } catch (SQLException e) {
            System.out.println("getAllStock - SQL Error: " + e.getMessage());
            e.printStackTrace();
        }
        return stockList;
    }

    public boolean updateStock(String bookId, int newQuantity) {
        String sql = "UPDATE stock SET quantity = ? WHERE book_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, newQuantity);
            stmt.setString(2, bookId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean addStock(String bookId, int quantityToAdd) {
        String sql = "UPDATE stock SET quantity = quantity + ? WHERE book_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, quantityToAdd);
            stmt.setString(2, bookId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean reduceStock(String bookId, int quantityToReduce) {
        String sql = "UPDATE stock SET quantity = GREATEST(0, quantity - ?) WHERE book_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, quantityToReduce);
            stmt.setString(2, bookId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteStock(String bookId) {
        String sql = "DELETE FROM stock WHERE book_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, bookId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getCurrentStock(String bookId) {
        Stock stock = getStock(bookId);
        return stock != null ? stock.getQuantity() : 0;
    }

    public boolean hasSufficientStock(String bookId, int requiredQuantity) {
        int currentStock = getCurrentStock(bookId);
        return currentStock >= requiredQuantity;
    }
}
