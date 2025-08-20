package com.pahanaedu.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.pahanaedu.model.Supplier;
import com.pahanaedu.model.SupplierOrder;

public class SupplierService {
    private static final String SUPPLIERS_FILE = "suppliers.txt";
    private static final String SUPPLIER_ORDERS_FILE = "supplier_orders.txt";
    private static SupplierService instance;
    private Map<String, Supplier> suppliers;
    private Map<String, SupplierOrder> supplierOrders;

    private SupplierService() {
        this.suppliers = new HashMap<>();
        this.supplierOrders = new HashMap<>();
        loadSuppliers();
        loadSupplierOrders();
    }

    public static SupplierService getInstance() {
        if (instance == null) {
            instance = new SupplierService();
        }
        return instance;
    }

    public boolean addSupplier(Supplier supplier) {
        if (suppliers.containsKey(supplier.getSupplierId())) {
            return false; // Supplier ID already exists
        }
        suppliers.put(supplier.getSupplierId(), supplier);
        saveSuppliers();
        return true;
    }

    public boolean updateSupplier(Supplier supplier) {
        if (!suppliers.containsKey(supplier.getSupplierId())) {
            return false; // Supplier not found
        }
        suppliers.put(supplier.getSupplierId(), supplier);
        saveSuppliers();
        return true;
    }

    public boolean deleteSupplier(String supplierId) {
        if (suppliers.remove(supplierId) != null) {
            saveSuppliers();
            return true;
        }
        return false;
    }

    public Supplier getSupplier(String supplierId) {
        return suppliers.get(supplierId);
    }

    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(suppliers.values());
    }

    public boolean createSupplierOrder(SupplierOrder order) {
        supplierOrders.put(order.getSupplierId() + "_" + order.getBookId() + "_" + order.getDate(), order);
        saveSupplierOrders();
        return true;
    }

    public List<SupplierOrder> getSupplierOrders(String supplierId) {
        List<SupplierOrder> orders = new ArrayList<>();
        for (SupplierOrder order : supplierOrders.values()) {
            if (order.getSupplierId().equals(supplierId)) {
                orders.add(order);
            }
        }
        return orders;
    }

    public List<SupplierOrder> getAllSupplierOrders() {
        return new ArrayList<>(supplierOrders.values());
    }

    public String generateSupplierId() {
        List<Supplier> suppliers = getAllSuppliers();
        int maxId = 0;
        for (Supplier supplier : suppliers) {
            try {
                int id = Integer.parseInt(supplier.getSupplierId().substring(1));
                if (id > maxId)
                    maxId = id;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return "SP" + String.format("%03d", maxId + 1);
    }

    private void loadSuppliers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SUPPLIERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Supplier supplier = Supplier.fromString(line);
                if (supplier != null) {
                    suppliers.put(supplier.getSupplierId(), supplier);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }

    private void loadSupplierOrders() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SUPPLIER_ORDERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                SupplierOrder order = SupplierOrder.fromString(line);
                if (order != null) {
                    supplierOrders.put(order.getSupplierId() + "_" + order.getBookId() + "_" + order.getDate(), order);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }

    private void saveSuppliers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SUPPLIERS_FILE))) {
            for (Supplier supplier : suppliers.values()) {
                writer.println(supplier.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveSupplierOrders() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SUPPLIER_ORDERS_FILE))) {
            for (SupplierOrder order : supplierOrders.values()) {
                writer.println(order.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
