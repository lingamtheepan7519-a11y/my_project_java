package com.pahanaedu.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Customer;
import com.pahanaedu.pattern.FacadePattern;
import com.pahanaedu.service.CustomerServiceMySQL;

@WebServlet("/customers")
public class CustomerServlet extends HttpServlet {
    private CustomerServiceMySQL customerService;
    private FacadePattern facadePattern;

    @Override
    public void init() throws ServletException {
        customerService = CustomerServiceMySQL.getInstance();
        facadePattern = new FacadePattern();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect("customers");
            return;
        }

        switch (action) {
            case "add":
                addCustomer(request, response);
                break;
            case "update":
                updateCustomer(request, response);
                break;
            case "delete":
                deleteCustomer(request, response);
                break;
            default:
                response.sendRedirect("customers");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("view".equals(action)) {
            String customerId = request.getParameter("customerId");
            Customer customer = customerService.getCustomer(customerId);
            request.setAttribute("customer", customer);
            request.getRequestDispatcher("customer-details.jsp").forward(request, response);
        } else {
            List<Customer> customers = customerService.getAllCustomers();
            request.setAttribute("customers", customers);
            request.getRequestDispatcher("customers.jsp").forward(request, response);
        }
    }

    private void addCustomer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String customerId = customerService.generateCustomerId();
            String firstName = request.getParameter("firstName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String address = request.getParameter("address");

            // Validate parameters - handle null values
            if (firstName == null || firstName.trim().isEmpty()) {
                request.setAttribute("error", "First name is required!");
                response.sendRedirect("customers");
                return;
            }

            // Set default values for null parameters
            if (email == null)
                email = "";
            if (phoneNumber == null)
                phoneNumber = "";
            if (address == null)
                address = "";

            // Create Customer object
            Customer customer = new Customer(customerId, firstName, email, phoneNumber, address);

            if (customerService.addCustomer(customer)) {
                request.setAttribute("message", "Customer added successfully!");
            } else {
                request.setAttribute("error", "Failed to add customer!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
        }

        response.sendRedirect("customers");
    }

    private void updateCustomer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String customerId = request.getParameter("customerId");
            String firstName = request.getParameter("firstName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String address = request.getParameter("address");

            Customer customer = new Customer(customerId, firstName, email, phoneNumber, address);

            if (customerService.updateCustomer(customer)) {
                request.setAttribute("message", "Customer updated successfully!");
            } else {
                request.setAttribute("error", "Customer not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
        }

        response.sendRedirect("customers");
    }

    private void deleteCustomer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String customerId = request.getParameter("customerId");

            if (customerService.deleteCustomer(customerId)) {
                request.setAttribute("message", "Customer deleted successfully!");
            } else {
                request.setAttribute("error", "Customer not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
        }

        response.sendRedirect("customers");
    }
}
