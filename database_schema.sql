-- Pahana Edu Billing System Database Schema
-- MySQL 8.0+

-- Create database
CREATE DATABASE IF NOT EXISTS pahanaedu_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE pahanaedu_db;

-- Users table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'EMPLOYEE', 'USER') NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Customers table
CREATE TABLE customers (
    customer_id VARCHAR(20) PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone_number VARCHAR(20),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Books table
CREATE TABLE books (
    book_id VARCHAR(20) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(100) NOT NULL,
    category ENUM('FICTION', 'NON_FICTION', 'SCIENCE', 'HISTORY', 'LITERATURE', 'TECHNOLOGY', 'OTHER') NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    publisher VARCHAR(100),
    publisher_year INT,
    stock_quantity INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Suppliers table
CREATE TABLE suppliers (
    supplier_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    email VARCHAR(100),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Employees table
CREATE TABLE employees (
    employee_id VARCHAR(20) PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone_number VARCHAR(20),
    address TEXT,
    position VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Sales table
CREATE TABLE sales (
    sales_id VARCHAR(20) PRIMARY KEY,
    customer_id VARCHAR(20) NOT NULL,
    sale_date DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE RESTRICT
);

-- Sale items table
CREATE TABLE sale_items (
    sales_item_id VARCHAR(20) PRIMARY KEY,
    sale_id VARCHAR(20) NOT NULL,
    book_id VARCHAR(20) NOT NULL,
    quantity INT NOT NULL,
    price_at_sale DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sale_id) REFERENCES sales(sales_id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE RESTRICT
);

-- Stock table
CREATE TABLE stock (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_id VARCHAR(20) NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE CASCADE,
    UNIQUE KEY unique_book_stock (book_id)
);

-- Orders table
CREATE TABLE orders (
    order_id VARCHAR(20) PRIMARY KEY,
    customer_id VARCHAR(20) NOT NULL,
    order_date DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status ENUM('PENDING', 'CONFIRMED', 'SHIPPED', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE RESTRICT
);

-- Supplier orders table
CREATE TABLE supplier_orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_id VARCHAR(20) NOT NULL,
    book_id VARCHAR(20) NOT NULL,
    order_date DATE NOT NULL,
    quantity INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id) ON DELETE RESTRICT,
    FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE RESTRICT
);

-- Insert default users
INSERT INTO users (username, password, role) VALUES
('admin', 'admin123', 'ADMIN'),
('user', 'user123', 'USER'),
('employee', 'emp123', 'EMPLOYEE');

-- Insert sample data
INSERT INTO customers (customer_id, first_name, email, phone_number, address) VALUES
('CUST001', 'John Doe', 'john.doe@email.com', '+94-11-123-4567', '123 Main St, Colombo 03'),
('CUST002', 'Jane Smith', 'jane.smith@email.com', '+94-11-234-5678', '456 Oak Ave, Colombo 04');

INSERT INTO books (book_id, title, author, category, price, publisher, publisher_year, stock_quantity) VALUES
('BK001', 'The Great Gatsby', 'F. Scott Fitzgerald', 'LITERATURE', 1500.00, 'Scribner', 1925, 10),
('BK002', 'To Kill a Mockingbird', 'Harper Lee', 'LITERATURE', 1200.00, 'Grand Central', 1960, 15),
('BK003', '1984', 'George Orwell', 'FICTION', 1000.00, 'Secker & Warburg', 1949, 8);

INSERT INTO suppliers (supplier_id, name, phone_number, email, address) VALUES
('SUP001', 'Book World Ltd', '+94-11-345-6789', 'info@bookworld.lk', '789 Supplier St, Colombo 02'),
('SUP002', 'Global Books', '+94-11-456-7890', 'contact@globalbooks.lk', '321 Vendor Rd, Colombo 01');

INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, address, position) VALUES
('EMP001', 'Alice', 'Johnson', 'alice.johnson@pahanaedu.lk', '+94-11-567-8901', '123 Employee St, Colombo', 'Sales Manager'),
('EMP002', 'Bob', 'Wilson', 'bob.wilson@pahanaedu.lk', '+94-11-678-9012', '456 Staff Ave, Colombo', 'Cashier');

-- Initialize stock
INSERT INTO stock (book_id, quantity) VALUES
('BK001', 10),
('BK002', 15),
('BK003', 8);

-- Create indexes for better performance
CREATE INDEX idx_customers_email ON customers(email);
CREATE INDEX idx_books_title ON books(title);
CREATE INDEX idx_books_author ON books(author);
CREATE INDEX idx_books_category ON books(category);
CREATE INDEX idx_sales_customer ON sales(customer_id);
CREATE INDEX idx_sales_date ON sales(sale_date);
CREATE INDEX idx_sale_items_sale ON sale_items(sale_id);
CREATE INDEX idx_sale_items_book ON sale_items(book_id);
CREATE INDEX idx_orders_customer ON orders(customer_id);
CREATE INDEX idx_orders_status ON orders(status);
