package com.pahanaedu.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Book;
import com.pahanaedu.util.DatabaseManager;

public class BookServiceMySQL {
    private static BookServiceMySQL instance;
    private DatabaseManager dbManager;

    private BookServiceMySQL() {
        dbManager = DatabaseManager.getInstance();
    }

    public static BookServiceMySQL getInstance() {
        if (instance == null) {
            instance = new BookServiceMySQL();
        }
        return instance;
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT book_id, title, author, category, price, publisher, publisher_year, stock_quantity FROM books";

        System.out.println("DEBUG: Executing SQL: " + sql);

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("DEBUG: Database connection successful");

            while (rs.next()) {
                Book book = new Book(
                        rs.getString("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getString("publisher"),
                        rs.getInt("publisher_year"),
                        rs.getInt("stock_quantity"));

                System.out.println("DEBUG: Found book: " + book.getBookId() + " - " + book.getTitle());
                books.add(book);
            }

            System.out.println("DEBUG: Total books found: " + books.size());

        } catch (SQLException e) {
            System.err.println("DEBUG: Database error in getAllBooks: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("DEBUG: General error in getAllBooks: " + e.getMessage());
            e.printStackTrace();
        }

        return books;
    }

    public Book getBookById(String bookId) {
        String sql = "SELECT book_id, title, author, category, price, publisher, publisher_year, stock_quantity FROM books WHERE book_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                            rs.getString("book_id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("category"),
                            rs.getDouble("price"),
                            rs.getString("publisher"),
                            rs.getInt("publisher_year"),
                            rs.getInt("stock_quantity"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addBook(Book book) {
        String sql = "INSERT INTO books (book_id, title, author, category, price, publisher, publisher_year, stock_quantity) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getBookId());
            stmt.setString(2, book.getTitle());
            stmt.setString(3, book.getAuthor());
            stmt.setString(4, book.getCategory());
            stmt.setDouble(5, book.getPrice());
            stmt.setString(6, book.getPublisher());
            stmt.setInt(7, book.getPublisherYear());
            stmt.setInt(8, book.getStockQuantity());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateBook(Book book) {
        String sql = "UPDATE books SET title = ?, author = ?, category = ?, price = ?, publisher = ?, publisher_year = ?, stock_quantity = ? WHERE book_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getCategory());
            stmt.setDouble(4, book.getPrice());
            stmt.setString(5, book.getPublisher());
            stmt.setInt(6, book.getPublisherYear());
            stmt.setInt(7, book.getStockQuantity());
            stmt.setString(8, book.getBookId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteBook(String bookId) {
        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, bookId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Book> searchBooks(String query) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT book_id, title, author, category, price, publisher, publisher_year, stock_quantity FROM books WHERE title LIKE ? OR author LIKE ? OR category LIKE ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            String searchPattern = "%" + query + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Book book = new Book(
                            rs.getString("book_id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("category"),
                            rs.getDouble("price"),
                            rs.getString("publisher"),
                            rs.getInt("publisher_year"),
                            rs.getInt("stock_quantity"));
                    books.add(book);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    public String generateBookId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(book_id, 2) AS UNSIGNED)) as maxId FROM books WHERE book_id LIKE 'B%'";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return "B" + String.format("%03d", maxId + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "B001";
    }
}
