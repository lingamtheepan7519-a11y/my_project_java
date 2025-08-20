package com.pahanaedu.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.pahanaedu.model.Book;
import com.pahanaedu.model.Sale;
import com.pahanaedu.model.SaleItem;

public class SaleService {
    private static final String SALES_FILE = "sales.txt";
    private static final String SALE_ITEMS_FILE = "sale_items.txt";
    private static SaleService instance;
    private Map<String, Sale> sales;
    private Map<String, SaleItem> saleItems;
    private BookServiceMySQL bookService;

    private SaleService() {
        this.sales = new HashMap<>();
        this.saleItems = new HashMap<>();
        this.bookService = BookServiceMySQL.getInstance();
        loadSales();
        loadSaleItems();
    }

    public static SaleService getInstance() {
        if (instance == null) {
            instance = new SaleService();
        }
        return instance;
    }

    public boolean createSale(Sale sale, List<SaleItem> items) {
        // Check if all books have sufficient stock
        for (SaleItem item : items) {
            Book book = bookService.getBookById(item.getBookId());
            if (book == null || book.getStockQuantity() < item.getQuantity()) {
                return false; // Insufficient stock
            }
        }

        // Create sale
        sales.put(sale.getSalesId(), sale);

        // Create sale items and update stock
        for (SaleItem item : items) {
            saleItems.put(item.getSalesItemId(), item);

            // Update book stock
            Book book = bookService.getBookById(item.getBookId());
            book.setStockQuantity(book.getStockQuantity() - item.getQuantity());
            bookService.updateBook(book);
        }

        saveSales();
        saveSaleItems();
        return true;
    }

    public Sale getSale(String salesId) {
        return sales.get(salesId);
    }

    public List<Sale> getAllSales() {
        return new ArrayList<>(sales.values());
    }

    public List<SaleItem> getSaleItems(String saleId) {
        List<SaleItem> items = new ArrayList<>();
        for (SaleItem item : saleItems.values()) {
            if (item.getSaleId().equals(saleId)) {
                items.add(item);
            }
        }
        return items;
    }

    public String generateSalesId() {
        List<Sale> sales = getAllSales();
        int maxId = 0;
        for (Sale sale : sales) {
            try {
                int id = Integer.parseInt(sale.getSalesId().substring(1));
                if (id > maxId)
                    maxId = id;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return "S" + String.format("%03d", maxId + 1);
    }

    public String generateSaleItemId() {
        List<SaleItem> items = new ArrayList<>(saleItems.values());
        int maxId = 0;
        for (SaleItem item : items) {
            try {
                int id = Integer.parseInt(item.getSalesItemId().substring(2));
                if (id > maxId)
                    maxId = id;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return "SI" + String.format("%03d", maxId + 1);
    }

    private void loadSales() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SALES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Sale sale = Sale.fromString(line);
                if (sale != null) {
                    sales.put(sale.getSalesId(), sale);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }

    private void loadSaleItems() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SALE_ITEMS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                SaleItem item = SaleItem.fromString(line);
                if (item != null) {
                    saleItems.put(item.getSalesItemId(), item);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, start with empty map
        }
    }

    private void saveSales() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SALES_FILE))) {
            for (Sale sale : sales.values()) {
                writer.println(sale.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveSaleItems() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SALE_ITEMS_FILE))) {
            for (SaleItem item : saleItems.values()) {
                writer.println(item.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
