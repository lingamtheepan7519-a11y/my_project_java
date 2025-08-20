package com.pahanaedu.pattern;

import java.util.List;

import com.pahanaedu.model.Book;
import com.pahanaedu.model.Customer;
import com.pahanaedu.model.Sale;
import com.pahanaedu.model.SaleItem;
import com.pahanaedu.service.BookServiceMySQL;
import com.pahanaedu.service.CustomerServiceMySQL;
import com.pahanaedu.service.SaleService;
import com.pahanaedu.service.StockService;

public class FacadePattern {
    private CustomerServiceMySQL customerService;
    private BookServiceMySQL bookService;
    private SaleService saleService;
    private StockService stockService;

    public FacadePattern() {
        this.customerService = CustomerServiceMySQL.getInstance();
        this.bookService = BookServiceMySQL.getInstance();
        this.saleService = SaleService.getInstance();
        this.stockService = StockService.getInstance();
    }

    /**
     * Simplified interface for customer registration
     */
    public boolean registerCustomer(Customer customer) {
        // Notify observers about new customer
        ObserverPattern.BillingSystemSubject notificationSystem = new ObserverPattern.BillingSystemSubject();
        notificationSystem.registerObserver(new ObserverPattern.LoggerObserver());
        notificationSystem.customerAdded(customer.getCustomerId(), customer.getFirstName());

        // Register customer
        return customerService.addCustomer(customer);
    }

    /**
     * Simplified interface for book registration
     */
    public boolean registerBook(Book book) {
        // Notify observers about new book
        ObserverPattern.BillingSystemSubject notificationSystem = new ObserverPattern.BillingSystemSubject();
        notificationSystem.registerObserver(new ObserverPattern.LoggerObserver());
        notificationSystem.itemAdded(book.getBookId(), book.getTitle());

        // Register book
        return bookService.addBook(book);
    }

    /**
     * Simplified interface for sale creation
     */
    public boolean createSale(Sale sale, List<SaleItem> items) {
        // Notify observers about new sale
        ObserverPattern.BillingSystemSubject notificationSystem = new ObserverPattern.BillingSystemSubject();
        notificationSystem.registerObserver(new ObserverPattern.LoggerObserver());
        notificationSystem.billGenerated(sale.getCustomerId(), sale.getTotalAmount());
        
        // Create sale
        return saleService.createSale(sale, items);
    }

    /**
     * Get all books
     */
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    /**
     * Get all customers
     */
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    /**
     * Get all sales
     */
    public List<Sale> getAllSales() {
        return saleService.getAllSales();
    }
}
