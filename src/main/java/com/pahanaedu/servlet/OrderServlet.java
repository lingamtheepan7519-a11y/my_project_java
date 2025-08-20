package com.pahanaedu.servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Order;
import com.pahanaedu.pattern.SingletonService;
import com.pahanaedu.service.OrderServiceMySQL;

public class OrderServlet extends HttpServlet {
    private OrderServiceMySQL orderService;

    @Override
    public void init() throws ServletException {
        orderService = SingletonService.getOrderService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                listOrders(request, response);
                break;
            case "view":
                viewOrder(request, response);
                break;
            case "edit":
                showEditOrderForm(request, response);
                break;
            case "delete":
                deleteOrder(request, response);
                break;
            default:
                listOrders(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                addOrder(request, response);
                break;
            case "update":
                updateOrder(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/orders");
                break;
        }
    }

    private void listOrders(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Order> orders = orderService.getAllOrders();

        // Calculate statistics
        double totalValue = 0.0;
        int pendingOrders = 0;
        int completedOrders = 0;

        if (orders != null && !orders.isEmpty()) {
            for (Order order : orders) {
                totalValue += order.getTotalAmount();
                if (order.getStatus() != null) {
                    if (order.getStatus().equalsIgnoreCase("pending")) {
                        pendingOrders++;
                    } else if (order.getStatus().equalsIgnoreCase("completed")) {
                        completedOrders++;
                    }
                }
            }
        }

        request.setAttribute("orders", orders);
        request.setAttribute("totalValue", String.format("%.2f", totalValue));
        request.setAttribute("pendingOrders", pendingOrders);
        request.setAttribute("completedOrders", completedOrders);

        request.getRequestDispatcher("/orders.jsp").forward(request, response);
    }

    private void viewOrder(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String orderId = request.getParameter("id");
        Order order = orderService.getOrder(orderId);

        request.setAttribute("order", order);
        request.getRequestDispatcher("/order-details.jsp").forward(request, response);
    }

    private void showEditOrderForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String orderId = request.getParameter("id");
        Order order = orderService.getOrder(orderId);

        request.setAttribute("order", order);
        request.getRequestDispatcher("/edit-order.jsp").forward(request, response);
    }

    private void addOrder(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String customerId = request.getParameter("customerId");
        double totalAmount = Double.parseDouble(request.getParameter("totalAmount"));
        String status = request.getParameter("status");

        String orderId = orderService.generateOrderId();
        Order order = new Order(orderId, customerId, LocalDate.now(), totalAmount, status);

        if (orderService.createOrder(order)) {
            request.setAttribute("message", "Order created successfully!");
        } else {
            request.setAttribute("error", "Failed to create order!");
        }

        response.sendRedirect(request.getContextPath() + "/orders");
    }

    private void updateOrder(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String orderId = request.getParameter("orderId");
        String customerId = request.getParameter("customerId");
        double totalAmount = Double.parseDouble(request.getParameter("totalAmount"));
        String status = request.getParameter("status");

        Order order = new Order(orderId, customerId, LocalDate.now(), totalAmount, status);

        if (orderService.updateOrder(order)) {
            request.setAttribute("message", "Order updated successfully!");
        } else {
            request.setAttribute("error", "Failed to update order!");
        }

        response.sendRedirect(request.getContextPath() + "/orders");
    }

    private void deleteOrder(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String orderId = request.getParameter("id");

        if (orderService.deleteOrder(orderId)) {
            request.setAttribute("message", "Order deleted successfully!");
        } else {
            request.setAttribute("error", "Failed to delete order!");
        }

        response.sendRedirect(request.getContextPath() + "/orders");
    }
}
