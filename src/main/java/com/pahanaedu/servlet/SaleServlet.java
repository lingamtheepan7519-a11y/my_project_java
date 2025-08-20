package com.pahanaedu.servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Book;
import com.pahanaedu.model.Sale;
import com.pahanaedu.model.SaleItem;
import com.pahanaedu.pattern.SingletonService;
import com.pahanaedu.service.BookServiceMySQL;
import com.pahanaedu.service.CustomerServiceMySQL;
import com.pahanaedu.service.SaleServiceMySQL;

public class SaleServlet extends HttpServlet {
    private SaleServiceMySQL saleService;
    private BookServiceMySQL bookService;
    private CustomerServiceMySQL customerService;

    @Override
    public void init() throws ServletException {
        saleService = SingletonService.getSaleService();
        bookService = SingletonService.getBookService();
        customerService = SingletonService.getCustomerService();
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
                listSales(request, response);
                break;
            case "view":
                viewSale(request, response);
                break;
            case "new":
                showNewSaleForm(request, response);
                break;
            default:
                listSales(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        // Debug logging
        System.out.println("doPost - action parameter: " + action);
        System.out.println("doPost - request method: " + request.getMethod());
        System.out.println("doPost - content type: " + request.getContentType());

        // Handle null action parameter
        if (action == null || action.trim().isEmpty()) {
            // Try to determine action from other parameters or default to create
            if (request.getParameter("customerId") != null) {
                action = "create";
                System.out.println("doPost - action inferred as 'create' from customerId parameter");
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action parameter is required");
                return;
            }
        }

        switch (action) {
            case "create":
                createSale(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/sales");
                break;
        }
    }

    private void listSales(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Sale> sales = saleService.getAllSales();

        // Calculate statistics
        double totalRevenue = 0.0;
        int todaySales = 0;
        double averageSale = 0.0;

        if (sales != null && !sales.isEmpty()) {
            for (Sale sale : sales) {
                totalRevenue += sale.getTotalAmount();
                if (sale.getSaleDate().equals(java.time.LocalDate.now())) {
                    todaySales++;
                }
            }
            averageSale = totalRevenue / sales.size();
        }

        request.setAttribute("sales", sales);
        request.setAttribute("totalRevenue", String.format("%.2f", totalRevenue));
        request.setAttribute("todaySales", todaySales);
        request.setAttribute("averageSale", String.format("%.2f", averageSale));

        request.getRequestDispatcher("/sales.jsp").forward(request, response);
    }

    private void viewSale(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String salesId = request.getParameter("id");
        Sale sale = saleService.getSale(salesId);
        List<SaleItem> items = saleService.getSaleItems(salesId);

        request.setAttribute("sale", sale);
        request.setAttribute("items", items);
        request.getRequestDispatcher("/sale-details.jsp").forward(request, response);
    }

    private void showNewSaleForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Book> books = bookService.getAllBooks();
        List<com.pahanaedu.model.Customer> customers = customerService.getAllCustomers();

        request.setAttribute("books", books);
        request.setAttribute("customers", customers);
        request.getRequestDispatcher("/new-sale.jsp").forward(request, response);
    }

    private void createSale(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String customerId = request.getParameter("customerId");
            String[] bookIds = request.getParameterValues("bookId");
            String[] quantities = request.getParameterValues("quantity");

            // Debug logging
            System.out.println("createSale - customerId: " + customerId);
            System.out.println(
                    "createSale - bookIds: " + (bookIds != null ? java.util.Arrays.toString(bookIds) : "null"));
            System.out.println("createSale - quantities: "
                    + (quantities != null ? java.util.Arrays.toString(quantities) : "null"));

            if (customerId == null || customerId.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Customer ID is required");
                return;
            }

            if (bookIds == null || quantities == null || bookIds.length == 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No books selected for sale!");
                return;
            }

            // Create sale
            String salesId = saleService.generateSalesId();
            double totalAmount = 0.0;
            List<SaleItem> saleItems = new ArrayList<>();

            for (int i = 0; i < bookIds.length; i++) {
                String bookId = bookIds[i];
                int quantity = Integer.parseInt(quantities[i]);

                Book book = bookService.getBookById(bookId);
                if (book != null && book.getStockQuantity() >= quantity) {
                    double itemTotal = book.getPrice() * quantity;
                    totalAmount += itemTotal;

                    String saleItemId = saleService.generateSaleItemId();
                    SaleItem saleItem = new SaleItem(saleItemId, salesId, bookId, quantity, book.getPrice());
                    saleItems.add(saleItem);
                }
            }

            if (saleItems.isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No valid books for sale!");
                return;
            }

            Sale sale = new Sale(salesId, customerId, LocalDate.now(), totalAmount);

            if (saleService.createSale(sale, saleItems)) {
                // Success - redirect to sales list
                response.sendRedirect(request.getContextPath() + "/sales?action=list&success=true&total="
                        + String.format("%.2f", totalAmount));
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to create sale!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error creating sale: " + e.getMessage());
        }
    }
}
