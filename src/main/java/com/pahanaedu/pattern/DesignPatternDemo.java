package com.pahanaedu.pattern;

import com.pahanaedu.model.Book;
import com.pahanaedu.model.Customer;
import com.pahanaedu.model.User;
import com.pahanaedu.service.BookServiceMySQL;
import com.pahanaedu.service.CustomerService;

public class DesignPatternDemo {

    public static void main(String[] args) {
        System.out.println("=== PAHANA EDU DESIGN PATTERNS DEMO ===\n");

        // Singleton Pattern Demo
        System.out.println("1. SINGLETON PATTERN:");
        BookServiceMySQL bookService1 = BookServiceMySQL.getInstance();
        BookServiceMySQL bookService2 = BookServiceMySQL.getInstance();
        System.out.println("BookService instances are the same: " + (bookService1 == bookService2));

        CustomerService customerService1 = CustomerService.getInstance();
        CustomerService customerService2 = CustomerService.getInstance();
        System.out.println("CustomerService instances are the same: " + (customerService1 == customerService2));
        System.out.println();

        // Factory Pattern Demo
        System.out.println("2. FACTORY PATTERN:");
        Book book1 = FactoryPattern.createBook("B001", "Java Programming", "John Smith", "Programming", 45.99,
                "Tech Books Inc", 2023, 50);
        Book book2 = FactoryPattern.createBook(FactoryPattern.BookType.FICTION, "B002", "Mystery Novel", "Jane Doe",
                29.99, "Fiction Press", 2023, 25);

        Customer customer1 = FactoryPattern.createCustomer("C001", "Alice Johnson", "alice@email.com", "555-0101", "123 Main St", FactoryPattern.CustomerType.REGULAR);
        User user1 = FactoryPattern.createUser("admin", "admin123", "ADMIN", FactoryPattern.UserType.ADMIN);

        System.out.println("Created Book: " + book1.getTitle() + " by " + book1.getAuthor());
        System.out.println("Created Book: " + book2.getTitle() + " (Category: " + book2.getCategory() + ")");
        System.out.println("Created Customer: " + customer1.getFirstName());
        System.out.println("Created User: " + user1.getUsername() + " with role " + user1.getRole());
        System.out.println();
        
        // Observer Pattern Demo
        System.out.println("3. OBSERVER PATTERN:");
        ObserverPattern.BillingSystemSubject subject = new ObserverPattern.BillingSystemSubject();
        subject.registerObserver(new ObserverPattern.LoggerObserver());
        subject.registerObserver(new ObserverPattern.NotificationObserver());
        subject.registerObserver(new ObserverPattern.StatisticsObserver());
        
        // Simulate some events
        subject.customerAdded("C001", "Alice Johnson");
        subject.itemAdded("B001", "Java Programming");
        subject.billGenerated("C001", 45.99);
        
        // Print statistics
        ObserverPattern.StatisticsObserver statsObserver = new ObserverPattern.StatisticsObserver();
        statsObserver.printSummary();
        
        System.out.println("=== DEMO COMPLETED ===");
    }
}
