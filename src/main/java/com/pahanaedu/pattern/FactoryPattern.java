package com.pahanaedu.pattern;

import com.pahanaedu.model.Book;
import com.pahanaedu.model.Customer;
import com.pahanaedu.model.User;

public class FactoryPattern {

    public enum BookType {
        FICTION, NON_FICTION, ACADEMIC, REFERENCE, CHILDREN
    }

    public enum CustomerType {
        REGULAR, PREMIUM, STUDENT, CORPORATE
    }

    public enum UserType {
        ADMIN, USER, MANAGER
    }

    public static Book createBook(String bookId, String title, String author, String category,
            double price, String publisher, int publisherYear, int stockQuantity) {
        return new Book(bookId, title, author, category, price, publisher, publisherYear, stockQuantity);
    }

    public static Book createBook(BookType type, String bookId, String title, String author,
            double price, String publisher, int publisherYear, int stockQuantity) {
        String category = type.name();
        return new Book(bookId, title, author, category, price, publisher, publisherYear, stockQuantity);
    }

    public static Customer createCustomer(String customerId, String firstName, String email, 
                                       String phoneNumber, String address, CustomerType type) {
        Customer customer = new Customer(customerId, firstName, email, phoneNumber, address);
        // You could add type-specific logic here
        return customer;
    }

    public static User createUser(String username, String password, String role, UserType type) {
        User user = new User(username, password, role);
        // You could add type-specific logic here
        return user;
    }
}
