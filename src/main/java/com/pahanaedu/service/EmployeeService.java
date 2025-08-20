package com.pahanaedu.service;

import com.pahanaedu.model.Employee;
import java.util.*;
import java.io.*;

public class EmployeeService {
    private static final String EMPLOYEES_FILE = "employees.txt";
    private static EmployeeService instance;
    private Map<String, Employee> employees;
    
    private EmployeeService() {
        this.employees = new HashMap<>();
        loadEmployees();
    }
    
    public static EmployeeService getInstance() {
        if (instance == null) {
            instance = new EmployeeService();
        }
        return instance;
    }
    
    public boolean addEmployee(Employee employee) {
        if (employees.containsKey(employee.getEmployeeId())) {
            return false; // Employee ID already exists
        }
        employees.put(employee.getEmployeeId(), employee);
        saveEmployees();
        return true;
    }
    
    public boolean updateEmployee(Employee employee) {
        if (!employees.containsKey(employee.getEmployeeId())) {
            return false; // Employee not found
        }
        employees.put(employee.getEmployeeId(), employee);
        saveEmployees();
        return true;
    }
    
    public boolean deleteEmployee(String employeeId) {
        if (employees.remove(employeeId) != null) {
            saveEmployees();
            return true;
        }
        return false;
    }
    
    public Employee getEmployee(String employeeId) {
        return employees.get(employeeId);
    }
    
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }
    
    public String generateEmployeeId() {
        List<Employee> employees = getAllEmployees();
        int maxId = 0;
        for (Employee employee : employees) {
            try {
                int id = Integer.parseInt(employee.getEmployeeId().substring(1));
                if (id > maxId) maxId = id;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return "E" + String.format("%03d", maxId + 1);
    }
    
    private void loadEmployees() {
        try (BufferedReader reader = new BufferedReader(new FileReader(EMPLOYEES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Employee employee = Employee.fromString(line);
                if (employee != null) {
                    employees.put(employee.getEmployeeId(), employee);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }
    
    private void saveEmployees() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(EMPLOYEES_FILE))) {
            for (Employee employee : employees.values()) {
                writer.println(employee.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
