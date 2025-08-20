package com.pahanaedu.service;

import com.pahanaedu.model.Customer;
import java.util.*;
import java.io.*;

public class CustomerService {
    private static final String CUSTOMER_FILE = "customers.txt";
    private static CustomerService instance;
    private Map<String, Customer> customers;
    
    private CustomerService() {
        this.customers = new HashMap<>();
        loadCustomers();
    }
    
    public static CustomerService getInstance() {
        if (instance == null) {
            instance = new CustomerService();
        }
        return instance;
    }
    
    public boolean addCustomer(Customer customer) {
        if (customers.containsKey(customer.getCustomerId())) {
            return false; // Customer ID already exists
        }
        customers.put(customer.getCustomerId(), customer);
        saveCustomers();
        return true;
    }
    
    public boolean updateCustomer(Customer customer) {
        if (!customers.containsKey(customer.getCustomerId())) {
            return false; // Customer not found
        }
        customers.put(customer.getCustomerId(), customer);
        saveCustomers();
        return true;
    }
    
    public boolean deleteCustomer(String customerId) {
        if (customers.remove(customerId) != null) {
            saveCustomers();
            return true;
        }
        return false;
    }
    
    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }
    
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
    
    public String generateCustomerId() {
        List<Customer> customers = getAllCustomers();
        int maxId = 0;
        for (Customer customer : customers) {
            try {
                int id = Integer.parseInt(customer.getCustomerId().substring(1));
                if (id > maxId) maxId = id;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return "C" + String.format("%03d", maxId + 1);
    }
    
    private void loadCustomers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Customer customer = Customer.fromString(line);
                if (customer != null) {
                    customers.put(customer.getCustomerId(), customer);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }
    
    private void saveCustomers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CUSTOMER_FILE))) {
            for (Customer customer : customers.values()) {
                writer.println(customer.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
