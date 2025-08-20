package com.pahanaedu.servlet;

import com.pahanaedu.model.Customer;
import com.pahanaedu.service.CustomerServiceMySQL;
import com.pahanaedu.util.DatabaseManager;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/test-db")
public class TestDatabaseServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html><head><title>Database Test</title></head><body>");
        html.append("<h1>Database Connection Test</h1>");
        
        try {
            // Test 1: Database Connection
            html.append("<h2>1. Testing Database Connection</h2>");
            DatabaseManager dbManager = DatabaseManager.getInstance();
            Connection conn = dbManager.getConnection();
            
            if (conn != null && !conn.isClosed()) {
                html.append("<p style='color: green;'>✅ Database connection successful!</p>");
                html.append("<p>Database: " + conn.getMetaData().getDatabaseProductName() + "</p>");
                html.append("<p>Version: " + conn.getMetaData().getDatabaseProductVersion() + "</p>");
                conn.close();
            } else {
                html.append("<p style='color: red;'>❌ Database connection failed!</p>");
            }
            
            // Test 2: Customer Service
            html.append("<h2>2. Testing Customer Service</h2>");
            CustomerServiceMySQL customerService = CustomerServiceMySQL.getInstance();
            
            // Test 3: Generate Customer ID
            String newCustomerId = customerService.generateCustomerId();
            html.append("<p>Generated Customer ID: <strong>" + newCustomerId + "</strong></p>");
            
            // Test 4: Add Test Customer
            html.append("<h2>3. Testing Customer Creation</h2>");
            Customer testCustomer = new Customer(newCustomerId, "Test User", "test@example.com", "1234567890", "Test Address");
            
            boolean added = customerService.addCustomer(testCustomer);
            if (added) {
                html.append("<p style='color: green;'>✅ Test customer added successfully!</p>");
                html.append("<p>Customer ID: " + testCustomer.getCustomerId() + "</p>");
                html.append("<p>Name: " + testCustomer.getFirstName() + "</p>");
                html.append("<p>Email: " + testCustomer.getEmail() + "</p>");
            } else {
                html.append("<p style='color: red;'>❌ Failed to add test customer!</p>");
            }
            
            // Test 5: Retrieve All Customers
            html.append("<h2>4. Testing Customer Retrieval</h2>");
            List<Customer> customers = customerService.getAllCustomers();
            html.append("<p>Total customers in database: <strong>" + customers.size() + "</strong></p>");
            
            if (!customers.isEmpty()) {
                html.append("<table border='1' style='border-collapse: collapse; width: 100%;'>");
                html.append("<tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Address</th></tr>");
                
                for (Customer customer : customers) {
                    html.append("<tr>");
                    html.append("<td>" + customer.getCustomerId() + "</td>");
                    html.append("<td>" + customer.getFirstName() + "</td>");
                    html.append("<td>" + customer.getEmail() + "</td>");
                    html.append("<td>" + customer.getPhoneNumber() + "</td>");
                    html.append("<td>" + customer.getAddress() + "</td>");
                    html.append("</tr>");
                }
                html.append("</table>");
            }
            
            // Test 6: Search Test Customer
            html.append("<h2>5. Testing Customer Search</h2>");
            Customer foundCustomer = customerService.getCustomer(newCustomerId);
            if (foundCustomer != null) {
                html.append("<p style='color: green;'>✅ Test customer found by ID!</p>");
                html.append("<p>Found: " + foundCustomer.getFirstName() + " (" + foundCustomer.getCustomerId() + ")</p>");
            } else {
                html.append("<p style='color: red;'>❌ Test customer not found!</p>");
            }
            
        } catch (Exception e) {
            html.append("<p style='color: red;'>❌ Error during testing: " + e.getMessage() + "</p>");
            html.append("<pre>" + e.toString() + "</pre>");
            e.printStackTrace();
        }
        
        html.append("<br><br>");
        html.append("<a href='customers.jsp'>Go to Customers Page</a> | ");
        html.append("<a href='index.jsp'>Go to Dashboard</a>");
        html.append("</body></html>");
        
        response.getWriter().write(html.toString());
    }
}
