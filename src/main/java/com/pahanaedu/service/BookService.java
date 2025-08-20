package com.pahanaedu.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.pahanaedu.model.Book;

public class BookService {
    private static final String BOOKS_FILE = "books.txt";
    private static BookService instance;

    private BookService() {
        initializeBooksFile();
    }

    public static BookService getInstance() {
        if (instance == null) {
            instance = new BookService();
        }
        return instance;
    }

    private void initializeBooksFile() {
        File file = new File(BOOKS_FILE);
        if (!file.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                // Add some sample books
                writer.println("B001|Java Programming|John Smith|Programming|45.99|Tech Books Inc|2023|50");
                writer.println("B002|Database Design|Jane Doe|Computer Science|39.99|Data Press|2022|30");
                writer.println("B003|Web Development|Mike Johnson|Programming|42.50|Web Publishers|2023|25");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
                Book book = Book.fromString(line);
                if (book != null) {
                    books.add(book);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return books;
    }

    public Book getBookById(String bookId) {
        List<Book> books = getAllBooks();
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                return book;
            }
        }
        return null;
    }

    public boolean addBook(Book book) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOKS_FILE, true))) {
            writer.println(book.toString());
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateBook(Book updatedBook) {
        List<Book> books = getAllBooks();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equals(updatedBook.getBookId())) {
                books.set(i, updatedBook);
                return saveAllBooks(books);
            }
        }
        return false;
    }

    public boolean deleteBook(String bookId) {
        List<Book> books = getAllBooks();
        books.removeIf(book -> book.getBookId().equals(bookId));
        return saveAllBooks(books);
    }

    private boolean saveAllBooks(List<Book> books) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOKS_FILE))) {
            for (Book book : books) {
                writer.println(book.toString());
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;

        }
    }

    public List<Book> searchBooks(String query) {
        String lowerQuery = query.toLowerCase();
        List<Book> allBooks = getAllBooks();
        List<Book> results = new ArrayList<>();

        for (Book book : allBooks) {
            if (book.getTitle().toLowerCase().contains(lowerQuery) ||
                    book.getAuthor().toLowerCase().contains(lowerQuery) ||
                    book.getCategory().toLowerCase().contains(lowerQuery)) {
                results.add(book);
            }
        }

        return results;
    }

    public String generateBookId() {
        List<Book> books = getAllBooks();
        int maxId = 0;
        for (Book book : books) {
            try {
                int id = Integer.parseInt(book.getBookId().substring(1));
                if (id > maxId)
                    maxId = id;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return "B" + String.format("%03d", maxId + 1);
    }
}
