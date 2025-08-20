package com.pahanaedu.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Supplier;
import com.pahanaedu.util.DatabaseManager;

public class SupplierServiceMySQL {
    private static SupplierServiceMySQL instance;
    private DatabaseManager dbManager;

    private SupplierServiceMySQL() {
        this.dbManager = DatabaseManager.getInstance();
    }

    public static SupplierServiceMySQL getInstance() {
        if (instance == null) {
            instance = new SupplierServiceMySQL();
        }
        return instance;
    }

    public boolean createSupplier(Supplier supplier) {
        String sql = "INSERT INTO suppliers (supplier_id, name, phone_number, email, address) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, supplier.getSupplierId());
            stmt.setString(2, supplier.getName());
            stmt.setString(3, supplier.getSupplierPhoneNumber());
            stmt.setString(4, supplier.getSupplierEmail());
            stmt.setString(5, supplier.getAddress());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Alias method for compatibility
    public boolean addSupplier(Supplier supplier) {
        return createSupplier(supplier);
    }

    public Supplier getSupplier(String supplierId) {
        String sql = "SELECT supplier_id, name, phone_number, email, address FROM suppliers WHERE supplier_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, supplierId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Supplier(
                            rs.getString("supplier_id"),
                            rs.getString("name"),
                            rs.getString("phone_number"),
                            rs.getString("email"),
                            rs.getString("address"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Supplier> getAllSuppliers() {
        List<Supplier> suppliers = new ArrayList<>();
        String sql = "SELECT supplier_id, name, phone_number, email, address FROM suppliers ORDER BY name";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("getAllSuppliers - Executing query: " + sql);
            int count = 0;
            while (rs.next()) {
                count++;
                String supplierId = rs.getString("supplier_id");
                String name = rs.getString("name");
                String phoneNumber = rs.getString("phone_number");
                String email = rs.getString("email");
                String address = rs.getString("address");
                
                System.out.println("getAllSuppliers - Found supplier: " + supplierId + " - " + name);
                
                Supplier supplier = new Supplier(
                        supplierId,
                        name,
                        phoneNumber,
                        email,
                        address);
                suppliers.add(supplier);
            }
            System.out.println("getAllSuppliers - Total suppliers found: " + count);
        } catch (SQLException e) {
            System.out.println("getAllSuppliers - SQL Error: " + e.getMessage());
            e.printStackTrace();
        }
        return suppliers;
    }

    public boolean updateSupplier(Supplier supplier) {
        String sql = "UPDATE suppliers SET name = ?, phone_number = ?, email = ?, address = ? WHERE supplier_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, supplier.getName());
            stmt.setString(2, supplier.getSupplierPhoneNumber());
            stmt.setString(3, supplier.getSupplierEmail());
            stmt.setString(4, supplier.getAddress());
            stmt.setString(5, supplier.getSupplierId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteSupplier(String supplierId) {
        String sql = "DELETE FROM suppliers WHERE supplier_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, supplierId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String generateSupplierId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(supplier_id, 2) AS UNSIGNED)) as maxId FROM suppliers WHERE supplier_id LIKE 'S%'";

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
}
