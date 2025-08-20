package com.pahanaedu.service;

import com.pahanaedu.model.Order;
import java.util.*;
import java.io.*;
import java.time.LocalDate;

public class OrderService {
    private static final String ORDERS_FILE = "orders.txt";
    private static OrderService instance;
    private Map<String, Order> orders;
    
    private OrderService() {
        this.orders = new HashMap<>();
        loadOrders();
    }
    
    public static OrderService getInstance() {
        if (instance == null) {
            instance = new OrderService();
        }
        return instance;
    }
    
    public boolean createOrder(Order order) {
        if (orders.containsKey(order.getOrderId())) {
            return false; // Order ID already exists
        }
        orders.put(order.getOrderId(), order);
        saveOrders();
        return true;
    }
    
    public boolean updateOrder(Order order) {
        if (!orders.containsKey(order.getOrderId())) {
            return false; // Order not found
        }
        orders.put(order.getOrderId(), order);
        saveOrders();
        return true;
    }
    
    public boolean deleteOrder(String orderId) {
        if (orders.remove(orderId) != null) {
            saveOrders();
            return true;
        }
        return false;
    }
    
    public Order getOrder(String orderId) {
        return orders.get(orderId);
    }
    
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }
    
    public List<Order> getOrdersByCustomer(String customerId) {
        List<Order> customerOrders = new ArrayList<>();
        for (Order order : orders.values()) {
            if (order.getCustomerId().equals(customerId)) {
                customerOrders.add(order);
            }
        }
        return customerOrders;
    }
    
    public List<Order> getOrdersByStatus(String status) {
        List<Order> statusOrders = new ArrayList<>();
        for (Order order : orders.values()) {
            if (order.getStatus().equals(status)) {
                statusOrders.add(order);
            }
        }
        return statusOrders;
    }
    
    public String generateOrderId() {
        List<Order> orders = getAllOrders();
        int maxId = 0;
        for (Order order : orders) {
            try {
                int id = Integer.parseInt(order.getOrderId().substring(1));
                if (id > maxId) maxId = id;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return "O" + String.format("%03d", maxId + 1);
    }
    
    private void loadOrders() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ORDERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Order order = Order.fromString(line);
                if (order != null) {
                    orders.put(order.getOrderId(), order);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }
    
    private void saveOrders() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ORDERS_FILE))) {
            for (Order order : orders.values()) {
                writer.println(order.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
