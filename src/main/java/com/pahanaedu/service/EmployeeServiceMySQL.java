package com.pahanaedu.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Employee;
import com.pahanaedu.util.DatabaseManager;

public class EmployeeServiceMySQL {
    private static EmployeeServiceMySQL instance;
    private DatabaseManager dbManager;

    private EmployeeServiceMySQL() {
        this.dbManager = DatabaseManager.getInstance();
    }

    public static EmployeeServiceMySQL getInstance() {
        if (instance == null) {
            instance = new EmployeeServiceMySQL();
        }
        return instance;
    }

    public boolean createEmployee(Employee employee) {
        String sql = "INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, address, position) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employee.getEmployeeId());
            stmt.setString(2, employee.getFirstName());
            stmt.setString(3, employee.getLastName());
            stmt.setString(4, employee.getEmail());
            stmt.setString(5, employee.getPhoneNumber());
            stmt.setString(6, employee.getAddress());
            stmt.setString(7, employee.getPosition());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Alias method for compatibility
    public boolean addEmployee(Employee employee) {
        return createEmployee(employee);
    }

    public Employee getEmployee(String employeeId) {
        String sql = "SELECT employee_id, first_name, last_name, email, phone_number, address, position FROM employees WHERE employee_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employeeId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getString("employee_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("email"),
                            rs.getString("phone_number"),
                            rs.getString("address"),
                            rs.getString("position"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT employee_id, first_name, last_name, email, phone_number, address, position FROM employees ORDER BY first_name, last_name";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("getAllEmployees - Executing query: " + sql);
            int count = 0;
            while (rs.next()) {
                count++;
                String employeeId = rs.getString("employee_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");

                System.out.println(
                        "getAllEmployees - Found employee: " + employeeId + " - " + firstName + " " + lastName);

                Employee employee = new Employee(
                        employeeId,
                        firstName,
                        lastName,
                        rs.getString("email"),
                        rs.getString("phone_number"),
                        rs.getString("address"),
                        rs.getString("position"));
                employees.add(employee);
            }
            System.out.println("getAllEmployees - Total employees found: " + count);
        } catch (SQLException e) {
            System.out.println("getAllEmployees - SQL Error: " + e.getMessage());
            e.printStackTrace();
        }
        return employees;
    }

    public boolean updateEmployee(Employee employee) {
        String sql = "UPDATE employees SET first_name = ?, last_name = ?, email = ?, phone_number = ?, address = ?, position = ? WHERE employee_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employee.getFirstName());
            stmt.setString(2, employee.getLastName());
            stmt.setString(3, employee.getEmail());
            stmt.setString(4, employee.getPhoneNumber());
            stmt.setString(5, employee.getAddress());
            stmt.setString(6, employee.getPosition());
            stmt.setString(7, employee.getEmployeeId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEmployee(String employeeId) {
        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employeeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String generateEmployeeId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(employee_id, 4) AS UNSIGNED)) as maxId FROM employees WHERE employee_id LIKE 'EMP%'";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return "EMP" + String.format("%03d", maxId + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "EMP001";
    }
}
