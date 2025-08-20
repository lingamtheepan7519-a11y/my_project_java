package com.pahanaedu.pattern;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern implementation for notifications
 * Notifies different components when important events occur
 */
public class ObserverPattern {
    
    /**
     * Observer interface
     */
    public interface Observer {
        void update(String event, Object data);
    }
    
    /**
     * Subject interface
     */
    public interface Subject {
        void registerObserver(Observer observer);
        void removeObserver(Observer observer);
        void notifyObservers(String event, Object data);
    }
    
    /**
     * Billing System Subject implementation
     */
    public static class BillingSystemSubject implements Subject {
        private List<Observer> observers = new ArrayList<>();
        
        @Override
        public void registerObserver(Observer observer) {
            if (!observers.contains(observer)) {
                observers.add(observer);
            }
        }
        
        @Override
        public void removeObserver(Observer observer) {
            observers.remove(observer);
        }
        
        @Override
        public void notifyObservers(String event, Object data) {
            for (Observer observer : observers) {
                observer.update(event, data);
            }
        }
        
        /**
         * Notify when a bill is generated
         */
        public void billGenerated(String customerAccount, double amount) {
            notifyObservers("BILL_GENERATED", 
                String.format("Bill generated for customer %s: Rs. %.2f", customerAccount, amount));
        }
        
        /**
         * Notify when a customer is added
         */
        public void customerAdded(String customerAccount, String customerName) {
            notifyObservers("CUSTOMER_ADDED", 
                String.format("New customer added: %s (Account: %s)", customerName, customerAccount));
        }
        
        /**
         * Notify when an item is added
         */
        public void itemAdded(String itemId, String itemName) {
            notifyObservers("ITEM_ADDED", 
                String.format("New item added: %s (ID: %s)", itemName, itemId));
        }
    }
    
    /**
     * Logger Observer implementation
     */
    public static class LoggerObserver implements Observer {
        @Override
        public void update(String event, Object data) {
            System.out.println("[LOGGER] " + event + ": " + data);
            // In a real application, this would write to a log file
        }
    }
    
    /**
     * Notification Observer implementation
     */
    public static class NotificationObserver implements Observer {
        @Override
        public void update(String event, Object data) {
            switch (event) {
                case "BILL_GENERATED":
                    System.out.println("[NOTIFICATION] 💰 " + data);
                    break;
                case "CUSTOMER_ADDED":
                    System.out.println("[NOTIFICATION] 👤 " + data);
                    break;
                case "ITEM_ADDED":
                    System.out.println("[NOTIFICATION] 📦 " + data);
                    break;
                default:
                    System.out.println("[NOTIFICATION] ℹ️ " + data);
            }
        }
    }
    
    /**
     * Statistics Observer implementation
     */
    public static class StatisticsObserver implements Observer {
        private int billCount = 0;
        private int customerCount = 0;
        private int itemCount = 0;
        
        @Override
        public void update(String event, Object data) {
            switch (event) {
                case "BILL_GENERATED":
                    billCount++;
                    System.out.println("[STATS] Total bills generated: " + billCount);
                    break;
                case "CUSTOMER_ADDED":
                    customerCount++;
                    System.out.println("[STATS] Total customers: " + customerCount);
                    break;
                case "ITEM_ADDED":
                    itemCount++;
                    System.out.println("[STATS] Total items: " + itemCount);
                    break;
            }
        }
        
        public void printSummary() {
            System.out.println("\n=== SYSTEM STATISTICS ===");
            System.out.println("Total Bills: " + billCount);
            System.out.println("Total Customers: " + customerCount);
            System.out.println("Total Items: " + itemCount);
            System.out.println("=======================\n");
        }
    }
}
