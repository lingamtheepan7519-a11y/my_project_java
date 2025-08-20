package com.pahanaedu.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Customer;
import com.pahanaedu.service.CustomerServiceMySQL;
import com.pahanaedu.util.DatabaseManager;

@WebServlet("/debug-customers")
public class DebugCustomerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html><head><title>Customer Debug</title>");
        html.append(
                "<style>body{font-family:Arial,sans-serif;margin:20px;} .success{color:green;} .error{color:red;}</style>");
        html.append("</head><body>");
        html.append("<h1>Customer Debug Information</h1>");

        try {
            // Test 1: Direct Database Connection
            html.append("<h2>1. Direct Database Test</h2>");
            DatabaseManager dbManager = DatabaseManager.getInstance();
            try (Connection conn = dbManager.getConnection();
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as total FROM customers")) {

                if (rs.next()) {
                    int total = rs.getInt("total");
                    html.append("<p class='success'>✅ Total customers in database: " + total + "</p>");

                    // Show all customers
                    try (ResultSet rs2 = stmt.executeQuery("SELECT * FROM customers")) {
                        html.append("<h3>All Customers:</h3>");
                        html.append(
                                "<table border='1'><tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Address</th></tr>");
                        while (rs2.next()) {
                            html.append("<tr>");
                            html.append("<td>" + rs2.getString("customer_id") + "</td>");
                            html.append("<td>" + rs2.getString("first_name") + "</td>");
                            html.append("<td>" + rs2.getString("email") + "</td>");
                            html.append("<td>" + rs2.getString("phone_number") + "</td>");
                            html.append("<td>" + rs2.getString("address") + "</td>");
                            html.append("</tr>");
                        }
                        html.append("</table>");
                    }
                }
            }

            // Test 2: Service Layer Test
            html.append("<h2>2. Service Layer Test</h2>");
            CustomerServiceMySQL customerService = CustomerServiceMySQL.getInstance();
            List<Customer> customers = customerService.getAllCustomers();
            html.append("<p class='success'>✅ Service returned " + customers.size() + " customers</p>");

            if (!customers.isEmpty()) {
                html.append("<h3>Customers from Service:</h3>");
                html.append(
                        "<table border='1'><tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Address</th></tr>");
                for (Customer c : customers) {
                    html.append("<tr>");
                    html.append("<td>" + c.getCustomerId() + "</td>");
                    html.append("<td>" + c.getFirstName() + "</td>");
                    html.append("<td>" + c.getEmail() + "</td>");
                    html.append("<td>" + c.getPhoneNumber() + "</td>");
                    html.append("<td>" + c.getAddress() + "</td>");
                    html.append("</tr>");
                }
                html.append("</table>");
            }

            html.append("<p><a href='customers.jsp'>← Back to Customers</a></p>");

        } catch (Exception e) {
            html.append("<p class='error'>❌ Error: " + e.getMessage() + "</p>");
            e.printStackTrace();
        }

        html.append("</body></html>");
        response.getWriter().write(html.toString());
    }
}
