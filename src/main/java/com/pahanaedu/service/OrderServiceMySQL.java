package com.pahanaedu.service;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Order;
import com.pahanaedu.util.DatabaseManager;

public class OrderServiceMySQL {
    private static OrderServiceMySQL instance;
    private DatabaseManager dbManager;

    private OrderServiceMySQL() {
        this.dbManager = DatabaseManager.getInstance();
    }

    public static OrderServiceMySQL getInstance() {
        if (instance == null) {
            instance = new OrderServiceMySQL();
        }
        return instance;
    }

    public boolean createOrder(Order order) {
        String sql = "INSERT INTO orders (order_id, customer_id, order_date, total_amount, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, order.getOrderId());
            stmt.setString(2, order.getCustomerId());
            stmt.setDate(3, Date.valueOf(order.getOrderDate()));
            stmt.setDouble(4, order.getTotalAmount());
            stmt.setString(5, order.getStatus());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Order getOrder(String orderId) {
        String sql = "SELECT order_id, customer_id, order_date, total_amount, status FROM orders WHERE order_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, orderId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Order(
                            rs.getString("order_id"),
                            rs.getString("customer_id"),
                            rs.getDate("order_date").toLocalDate(),
                            rs.getDouble("total_amount"),
                            rs.getString("status"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT order_id, customer_id, order_date, total_amount, status FROM orders ORDER BY order_date DESC";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("getAllOrders - Executing query: " + sql);
            int count = 0;
            while (rs.next()) {
                count++;
                String orderId = rs.getString("order_id");
                String customerId = rs.getString("customer_id");
                
                System.out.println("getAllOrders - Found order: " + orderId + " - Customer: " + customerId);
                
                Order order = new Order(
                        orderId,
                        customerId,
                        rs.getDate("order_date").toLocalDate(),
                        rs.getDouble("total_amount"),
                        rs.getString("status"));
                orders.add(order);
            }
            System.out.println("getAllOrders - Total orders found: " + count);
        } catch (SQLException e) {
            System.out.println("getAllOrders - SQL Error: " + e.getMessage());
            e.printStackTrace();
        }
        return orders;
    }

    public List<Order> getOrdersByCustomer(String customerId) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT order_id, customer_id, order_date, total_amount, status FROM orders WHERE customer_id = ? ORDER BY order_date DESC";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Order order = new Order(
                            rs.getString("order_id"),
                            rs.getString("customer_id"),
                            rs.getDate("order_date").toLocalDate(),
                            rs.getDouble("total_amount"),
                            rs.getString("status"));
                    orders.add(order);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    public boolean updateOrderStatus(String orderId, String status) {
        String sql = "UPDATE orders SET status = ? WHERE order_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setString(2, orderId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Alias method for compatibility
    public boolean updateOrder(Order order) {
        String sql = "UPDATE orders SET customer_id = ?, order_date = ?, total_amount = ?, status = ? WHERE order_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, order.getCustomerId());
            stmt.setDate(2, Date.valueOf(order.getOrderDate()));
            stmt.setDouble(3, order.getTotalAmount());
            stmt.setString(4, order.getStatus());
            stmt.setString(5, order.getOrderId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteOrder(String orderId) {
        String sql = "DELETE FROM orders WHERE order_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, orderId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String generateOrderId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(order_id, 2) AS UNSIGNED)) as maxId FROM orders WHERE order_id LIKE 'O%'";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return "O" + String.format("%03d", maxId + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "O001";
    }
}
