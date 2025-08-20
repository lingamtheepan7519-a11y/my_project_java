package com.pahanaedu.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Customer;
import com.pahanaedu.util.DatabaseManager;

public class CustomerServiceMySQL {
    private static CustomerServiceMySQL instance;
    private DatabaseManager dbManager;

    private CustomerServiceMySQL() {
        dbManager = DatabaseManager.getInstance();
    }

    public static CustomerServiceMySQL getInstance() {
        if (instance == null) {
            instance = new CustomerServiceMySQL();
        }
        return instance;
    }

    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT customer_id, first_name, email, phone_number, address FROM customers";

        System.out.println("DEBUG: Executing SQL: " + sql);

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("DEBUG: Database connection successful");

            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getString("customer_id"),
                        rs.getString("first_name"),
                        rs.getString("email"),
                        rs.getString("phone_number"),
                        rs.getString("address"));

                System.out.println(
                        "DEBUG: Found customer: " + customer.getCustomerId() + " - " + customer.getFirstName());
                customers.add(customer);
            }

            System.out.println("DEBUG: Total customers found: " + customers.size());

        } catch (SQLException e) {
            System.err.println("DEBUG: Database error in getAllCustomers: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("DEBUG: General error in getAllCustomers: " + e.getMessage());
            e.printStackTrace();
        }

        return customers;
    }

    public Customer getCustomer(String customerId) {
        String sql = "SELECT customer_id, first_name, email, phone_number, address FROM customers WHERE customer_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                            rs.getString("customer_id"),
                            rs.getString("first_name"),
                            rs.getString("email"),
                            rs.getString("phone_number"),
                            rs.getString("address"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (customer_id, first_name, email, phone_number, address) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customer.getCustomerId());
            stmt.setString(2, customer.getFirstName());
            stmt.setString(3, customer.getEmail());
            stmt.setString(4, customer.getPhoneNumber());
            stmt.setString(5, customer.getAddress());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET first_name = ?, email = ?, phone_number = ?, address = ? WHERE customer_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customer.getFirstName());
            stmt.setString(2, customer.getEmail());
            stmt.setString(3, customer.getPhoneNumber());
            stmt.setString(4, customer.getAddress());
            stmt.setString(5, customer.getCustomerId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteCustomer(String customerId) {
        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customerId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String generateCustomerId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(customer_id, 2) AS UNSIGNED)) as maxId FROM customers WHERE customer_id LIKE 'C%'";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return "C" + String.format("%03d", maxId + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "C001";
    }

    public List<Customer> searchCustomers(String searchTerm) {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT customer_id, first_name, email, phone_number, address FROM customers WHERE first_name LIKE ? OR email LIKE ? OR customer_id LIKE ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            String searchPattern = "%" + searchTerm + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Customer customer = new Customer(
                            rs.getString("customer_id"),
                            rs.getString("first_name"),
                            rs.getString("email"),
                            rs.getString("phone_number"),
                            rs.getString("address"));
                    customers.add(customer);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }
}
