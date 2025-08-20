package com.pahanaedu.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Book;
import com.pahanaedu.pattern.FacadePattern;
import com.pahanaedu.pattern.FactoryPattern;
import com.pahanaedu.pattern.SingletonService;
import com.pahanaedu.service.BookServiceMySQL;

public class BookServlet extends HttpServlet {
    private BookServiceMySQL bookService;
    private FacadePattern facadePattern;

    @Override
    public void init() throws ServletException {
        bookService = SingletonService.getBookService();
        facadePattern = new FacadePattern();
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
                listBooks(request, response);
                break;
            case "search":
                searchBooks(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteBook(request, response);
                break;
            default:
                listBooks(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                addBook(request, response);
                break;
            case "update":
                updateBook(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/books");
                break;
        }
    }

    private void listBooks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Book> books = bookService.getAllBooks();
        request.setAttribute("books", books);
        request.getRequestDispatcher("/books.jsp").forward(request, response);
    }

    private void searchBooks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String query = request.getParameter("query");
        List<Book> books = bookService.searchBooks(query);
        request.setAttribute("books", books);
        request.setAttribute("searchQuery", query);
        request.getRequestDispatcher("/books.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String bookId = request.getParameter("id");
        Book book = bookService.getBookById(bookId);
        request.setAttribute("book", book);
        request.getRequestDispatcher("/books.jsp").forward(request, response);
    }

    private void addBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String bookId = bookService.generateBookId();
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");
        double price = Double.parseDouble(request.getParameter("price"));
        String publisher = request.getParameter("publisher");
        int publisherYear = Integer.parseInt(request.getParameter("publisherYear"));
        int stockQuantity = Integer.parseInt(request.getParameter("stockQuantity"));

        Book book = FactoryPattern.createBook(bookId, title, author, category, price, publisher, publisherYear,
                stockQuantity);

        boolean success = facadePattern.registerBook(book);

        if (success) {
            request.setAttribute("message", "Book added successfully!");
        } else {
            request.setAttribute("error", "Failed to add book!");
        }

        response.sendRedirect(request.getContextPath() + "/books");
    }

    private void updateBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String bookId = request.getParameter("bookId");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");
        double price = Double.parseDouble(request.getParameter("price"));
        String publisher = request.getParameter("publisher");
        int publisherYear = Integer.parseInt(request.getParameter("publisherYear"));
        int stockQuantity = Integer.parseInt(request.getParameter("stockQuantity"));

        Book book = new Book(bookId, title, author, category, price, publisher, publisherYear, stockQuantity);

        boolean success = bookService.updateBook(book);

        if (success) {
            request.setAttribute("message", "Book updated successfully!");
        } else {
            request.setAttribute("error", "Failed to update book!");
        }

        response.sendRedirect(request.getContextPath() + "/books");
    }

    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String bookId = request.getParameter("id");
        boolean success = bookService.deleteBook(bookId);

        if (success) {
            request.setAttribute("message", "Book deleted successfully!");
        } else {
            request.setAttribute("error", "Failed to delete book!");
        }

        response.sendRedirect(request.getContextPath() + "/books");
    }
}
