package com.pahanaedu.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Book;
import com.pahanaedu.model.Stock;
import com.pahanaedu.pattern.SingletonService;
import com.pahanaedu.service.BookServiceMySQL;
import com.pahanaedu.service.StockServiceMySQL;

public class StockServlet extends HttpServlet {
    private StockServiceMySQL stockService;
    private BookServiceMySQL bookService;

    @Override
    public void init() throws ServletException {
        stockService = SingletonService.getStockService();
        bookService = SingletonService.getBookService();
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
                listStock(request, response);
                break;
            case "update":
                showUpdateStockForm(request, response);
                break;
            default:
                listStock(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "update":
                updateStock(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/stock");
                break;
        }
    }

    private void listStock(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Stock> stockList = stockService.getAllStock();
        List<Book> books = bookService.getAllBooks();

        // Calculate statistics
        int totalStock = 0;
        int lowStock = 0;
        int outOfStock = 0;

        if (stockList != null && !stockList.isEmpty()) {
            for (Stock stock : stockList) {
                totalStock += stock.getQuantity();
                if (stock.getQuantity() < 10) {
                    lowStock++;
                }
                if (stock.getQuantity() == 0) {
                    outOfStock++;
                }
            }
        }

        request.setAttribute("stockList", stockList);
        request.setAttribute("books", books);
        request.setAttribute("totalStock", totalStock);
        request.setAttribute("lowStock", lowStock);
        request.setAttribute("outOfStock", outOfStock);

        request.getRequestDispatcher("/stock.jsp").forward(request, response);
    }

    private void showUpdateStockForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String bookId = request.getParameter("bookId");
        Book book = bookService.getBookById(bookId);
        Stock stock = stockService.getStock(bookId);

        request.setAttribute("book", book);
        request.setAttribute("stock", stock);
        request.getRequestDispatcher("/update-stock.jsp").forward(request, response);
    }

    private void updateStock(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String bookId = request.getParameter("bookId");
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        if (stockService.updateStock(bookId, quantity)) {
            request.setAttribute("message", "Stock updated successfully!");
        } else {
            request.setAttribute("error", "Failed to update stock!");
        }

        response.sendRedirect(request.getContextPath() + "/stock");
    }
}
