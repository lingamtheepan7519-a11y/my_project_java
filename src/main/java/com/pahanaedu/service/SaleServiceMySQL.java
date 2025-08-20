package com.pahanaedu.service;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Book;
import com.pahanaedu.model.Sale;
import com.pahanaedu.model.SaleItem;
import com.pahanaedu.util.DatabaseManager;

public class SaleServiceMySQL {
    private static SaleServiceMySQL instance;
    private DatabaseManager dbManager;
    private BookServiceMySQL bookService;

    private SaleServiceMySQL() {
        this.dbManager = DatabaseManager.getInstance();
        this.bookService = BookServiceMySQL.getInstance();
    }

    public static SaleServiceMySQL getInstance() {
        if (instance == null) {
            instance = new SaleServiceMySQL();
        }
        return instance;
    }

    public boolean createSale(Sale sale, List<SaleItem> items) {
        Connection conn = null;
        try {
            conn = dbManager.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // Check if all books have sufficient stock
            for (SaleItem item : items) {
                Book book = bookService.getBookById(item.getBookId());
                if (book == null || book.getStockQuantity() < item.getQuantity()) {
                    System.out.println("Insufficient stock for book: " + item.getBookId() + ", required: "
                            + item.getQuantity() + ", available: " + (book != null ? book.getStockQuantity() : 0));
                    conn.rollback();
                    return false; // Insufficient stock
                }
            }

            // Insert sale
            String insertSaleSQL = "INSERT INTO sales (sales_id, customer_id, sale_date, total_amount) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(insertSaleSQL)) {
                stmt.setString(1, sale.getSalesId());
                stmt.setString(2, sale.getCustomerId());
                stmt.setDate(3, Date.valueOf(sale.getSaleDate()));
                stmt.setDouble(4, sale.getTotalAmount());

                int result = stmt.executeUpdate();
                System.out.println("Sale insert result: " + result);
                if (result != 1) {
                    conn.rollback();
                    return false;
                }
            }

            // Insert sale items
            String insertItemSQL = "INSERT INTO sale_items (sales_item_id, sale_id, book_id, quantity, price_at_sale) VALUES (?, ?, ?, ?, ?)";
            for (SaleItem item : items) {
                try (PreparedStatement stmt = conn.prepareStatement(insertItemSQL)) {
                    stmt.setString(1, item.getSalesItemId());
                    stmt.setString(2, item.getSaleId());
                    stmt.setString(3, item.getBookId());
                    stmt.setInt(4, item.getQuantity());
                    stmt.setDouble(5, item.getPriceAtSale());

                    int result = stmt.executeUpdate();
                    System.out.println("Sale item insert result: " + result + " for item: " + item.getSalesItemId());
                    if (result != 1) {
                        conn.rollback();
                        return false;
                    }
                }
            }

            // Update book stock using direct SQL
            for (SaleItem item : items) {
                String updateStockSQL = "UPDATE books SET stock_quantity = stock_quantity - ? WHERE book_id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateStockSQL)) {
                    stmt.setInt(1, item.getQuantity());
                    stmt.setString(2, item.getBookId());

                    int result = stmt.executeUpdate();
                    System.out.println("Stock update result: " + result + " for book: " + item.getBookId()
                            + ", reduced by: " + item.getQuantity());
                    if (result != 1) {
                        conn.rollback();
                        return false;
                    }
                }
            }

            conn.commit(); // Commit transaction
            System.out.println("Sale created successfully: " + sale.getSalesId());
            return true;

        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            System.out.println("Error creating sale: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public Sale getSale(String salesId) {
        String sql = "SELECT sales_id, customer_id, sale_date, total_amount FROM sales WHERE sales_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, salesId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Sale(
                            rs.getString("sales_id"),
                            rs.getString("customer_id"),
                            rs.getDate("sale_date").toLocalDate(),
                            rs.getDouble("total_amount"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Sale> getAllSales() {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT sales_id, customer_id, sale_date, total_amount FROM sales ORDER BY sale_date DESC";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("getAllSales - Executing query: " + sql);
            int count = 0;
            while (rs.next()) {
                count++;
                String salesId = rs.getString("sales_id");
                String customerId = rs.getString("customer_id");
                java.sql.Date saleDate = rs.getDate("sale_date");
                double totalAmount = rs.getDouble("total_amount");

                System.out.println("getAllSales - Found sale: " + salesId + ", customer: " + customerId + ", date: "
                        + saleDate + ", amount: " + totalAmount);

                Sale sale = new Sale(
                        salesId,
                        customerId,
                        saleDate.toLocalDate(),
                        totalAmount);
                sales.add(sale);
            }
            System.out.println("getAllSales - Total sales found: " + count);
        } catch (SQLException e) {
            System.out.println("getAllSales - SQL Error: " + e.getMessage());
            e.printStackTrace();
        }
        return sales;
    }

    public List<SaleItem> getSaleItems(String saleId) {
        List<SaleItem> items = new ArrayList<>();
        String sql = "SELECT sales_item_id, sale_id, book_id, quantity, price_at_sale FROM sale_items WHERE sale_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, saleId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    SaleItem item = new SaleItem(
                            rs.getString("sales_item_id"),
                            rs.getString("sale_id"),
                            rs.getString("book_id"),
                            rs.getInt("quantity"),
                            rs.getDouble("price_at_sale"));
                    items.add(item);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public String generateSalesId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(sales_id, 2) AS UNSIGNED)) as maxId FROM sales WHERE sales_id LIKE 'S%'";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return "S" + String.format("%03d", maxId + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "S001";
    }

    public String generateSaleItemId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(sales_item_id, 3) AS UNSIGNED)) as maxId FROM sale_items WHERE sales_item_id LIKE 'SI%'";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return "SI" + String.format("%03d", maxId + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "SI001";
    }
}
