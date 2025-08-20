package com.pahanaedu.pattern;

import com.pahanaedu.service.AuthService;
import com.pahanaedu.service.BookServiceMySQL;
import com.pahanaedu.service.CustomerServiceMySQL;
import com.pahanaedu.service.EmployeeServiceMySQL;
import com.pahanaedu.service.OrderServiceMySQL;
import com.pahanaedu.service.SaleServiceMySQL;
import com.pahanaedu.service.StockServiceMySQL;
import com.pahanaedu.service.SupplierServiceMySQL;

public class SingletonService {
    private static AuthService authService;
    private static BookServiceMySQL bookService;
    private static CustomerServiceMySQL customerService;
    private static SaleServiceMySQL saleService;
    private static StockServiceMySQL stockService;
    private static SupplierServiceMySQL supplierService;
    private static EmployeeServiceMySQL employeeService;
    private static OrderServiceMySQL orderService;

    public static AuthService getAuthService() {
        if (authService == null) {
            authService = AuthService.getInstance();
        }
        return authService;
    }

    public static BookServiceMySQL getBookService() {
        if (bookService == null) {
            bookService = BookServiceMySQL.getInstance();
        }
        return bookService;
    }

    public static CustomerServiceMySQL getCustomerService() {
        if (customerService == null) {
            customerService = CustomerServiceMySQL.getInstance();
        }
        return customerService;
    }

    public static SaleServiceMySQL getSaleService() {
        if (saleService == null) {
            saleService = SaleServiceMySQL.getInstance();
        }
        return saleService;
    }

    public static StockServiceMySQL getStockService() {
        if (stockService == null) {
            stockService = StockServiceMySQL.getInstance();
        }
        return stockService;
    }

    public static SupplierServiceMySQL getSupplierService() {
        if (supplierService == null) {
            supplierService = SupplierServiceMySQL.getInstance();
        }
        return supplierService;
    }

    public static EmployeeServiceMySQL getEmployeeService() {
        if (employeeService == null) {
            employeeService = EmployeeServiceMySQL.getInstance();
        }
        return employeeService;
    }

    public static OrderServiceMySQL getOrderService() {
        if (orderService == null) {
            orderService = OrderServiceMySQL.getInstance();
        }
        return orderService;
    }
}
