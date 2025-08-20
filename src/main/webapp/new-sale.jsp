<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>New Sale - Pahana Edu</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #2c3e50;
            --secondary-color: #34495e;
            --accent-color: #3498db;
            --success-color: #27ae60;
            --warning-color: #f39c12;
            --danger-color: #e74c3c;
            --light-color: #ecf0f1;
            --dark-color: #2c3e50;
        }
        
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        
        .sidebar {
            background: linear-gradient(180deg, var(--primary-color) 0%, var(--secondary-color) 100%);
            min-height: 100vh;
            box-shadow: 4px 0 15px rgba(0,0,0,0.1);
            position: fixed;
            left: 0;
            top: 0;
            z-index: 1000;
        }
        
        .sidebar-header {
            background: rgba(255,255,255,0.1);
            padding: 1.5rem;
            border-bottom: 1px solid rgba(255,255,255,0.1);
        }
        
        .sidebar-brand {
            color: white;
            font-size: 1.5rem;
            font-weight: bold;
            text-decoration: none;
        }
        
        .nav-link {
            color: rgba(255,255,255,0.8);
            padding: 0.75rem 1.5rem;
            border-radius: 8px;
            margin: 0.25rem 0.5rem;
            transition: all 0.3s ease;
            border: 1px solid transparent;
        }
        
        .nav-link:hover {
            color: white;
            background: rgba(255,255,255,0.1);
            border-color: rgba(255,255,255,0.2);
            transform: translateX(5px);
        }
        
        .nav-link.active {
            background: var(--accent-color);
            color: white;
            border-color: var(--accent-color);
        }
        
        .main-content {
            margin-left: 280px;
            padding: 2rem;
        }
        
        .card {
            background: rgba(255,255,255,0.95);
            border: none;
            border-radius: 15px;
            box-shadow: 0 8px 32px rgba(0,0,0,0.1);
            backdrop-filter: blur(10px);
            margin-bottom: 2rem;
        }
        
        .card-header {
            background: linear-gradient(135deg, var(--accent-color), var(--primary-color));
            color: white;
            border-radius: 15px 15px 0 0 !important;
            padding: 1.5rem;
            border: none;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, var(--accent-color), var(--primary-color));
            border: none;
            border-radius: 25px;
            padding: 0.75rem 2rem;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        
        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(52, 152, 219, 0.3);
        }
        
        .btn-secondary {
            background: linear-gradient(135deg, var(--secondary-color), var(--dark-color));
            border: none;
            border-radius: 25px;
            padding: 0.75rem 2rem;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        
        .btn-secondary:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(44, 62, 80, 0.3);
        }
        
        .form-control, .form-select {
            border-radius: 10px;
            border: 2px solid #e9ecef;
            padding: 0.75rem 1rem;
            transition: all 0.3s ease;
        }
        
        .form-control:focus, .form-select:focus {
            border-color: var(--accent-color);
            box-shadow: 0 0 0 0.2rem rgba(52, 152, 219, 0.25);
        }
        
        .book-item {
            background: #f8f9fa;
            border-radius: 10px;
            padding: 1rem;
            margin-bottom: 1rem;
            border: 2px solid #e9ecef;
            transition: all 0.3s ease;
        }
        
        .book-item:hover {
            border-color: var(--accent-color);
            box-shadow: 0 4px 15px rgba(52, 152, 219, 0.1);
        }
        
        .remove-book {
            color: var(--danger-color);
            cursor: pointer;
            transition: all 0.3s ease;
        }
        
        .remove-book:hover {
            transform: scale(1.2);
        }
        
        .stats-card {
            background: rgba(255,255,255,0.95);
            border-radius: 15px;
            padding: 1.5rem;
            box-shadow: 0 8px 32px rgba(0,0,0,0.1);
            backdrop-filter: blur(10px);
            margin-bottom: 1rem;
        }
        
        .stats-number {
            font-size: 2rem;
            font-weight: bold;
            color: var(--accent-color);
        }
        
        .stats-label {
            color: var(--secondary-color);
            font-size: 0.9rem;
            text-transform: uppercase;
            letter-spacing: 1px;
        }
        
        .stats-icon {
            font-size: 2.5rem;
            color: var(--accent-color);
            opacity: 0.7;
        }
    </style>
</head>
<body>
    <!-- Sidebar -->
    <div class="sidebar" style="width: 280px;">
        <div class="sidebar-header">
            <a href="dashboard" class="sidebar-brand">
                <i class="fas fa-graduation-cap me-2"></i>Pahana Edu
            </a>
        </div>
        
        <nav class="mt-3">
            <a class="nav-link" href="dashboard">
                <i class="fas fa-tachometer-alt me-2"></i>Dashboard
            </a>
            <a class="nav-link" href="customers">
                <i class="fas fa-users me-2"></i>Customers
            </a>
            <a class="nav-link" href="books">
                <i class="fas fa-book me-2"></i>Books
            </a>
            <a class="nav-link active" href="sales">
                <i class="fas fa-shopping-cart me-2"></i>Sales
            </a>
            <a class="nav-link" href="orders">
                <i class="fas fa-clipboard-list me-2"></i>Orders
            </a>
            <a class="nav-link" href="employees">
                <i class="fas fa-user-tie me-2"></i>Employees
            </a>
            <a class="nav-link" href="suppliers">
                <i class="fas fa-truck me-2"></i>Suppliers
            </a>
            <a class="nav-link" href="stock">
                <i class="fas fa-boxes me-2"></i>Stock
            </a>
            
        </nav>
        
        <div class="mt-auto p-3">
            <div class="text-white text-center">
                <div>Welcome, ${sessionScope.username}</div>
                <small>${sessionScope.role}</small>
            </div>
            
            <div class="mt-3">
                <a href="logout" class="btn btn-outline-light w-100">
                    <i class="fas fa-sign-out-alt me-2"></i>Logout
                </a>
            </div>
        </div>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <div class="container-fluid">
            <!-- Header -->
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h1 class="text-white">
                    <i class="fas fa-plus me-3"></i>Create New Sale
                </h1>
                <a href="sales" class="btn btn-secondary">
                    <i class="fas fa-arrow-left me-2"></i>Back to Sales
                </a>
            </div>

            <!-- Sale Form -->
            <div class="card">
                <div class="card-header">
                    <h4 class="mb-0">
                        <i class="fas fa-shopping-cart me-2"></i>Sale Information
                    </h4>
                </div>
                <div class="card-body">
                    <form id="saleForm">
                        
                        <!-- Customer Selection -->
                        <div class="row mb-4">
                            <div class="col-md-6">
                                <label class="form-label">Customer *</label>
                                <select class="form-select" name="customerId" required>
                                    <option value="">Select Customer</option>
                                    <c:forEach var="customer" items="${customers}">
                                        <option value="${customer.customerId}">
                                            ${customer.customerId} - ${customer.firstName}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Sale Date</label>
                                <input type="date" class="form-control" name="saleDate" 
                                       value="${java.time.LocalDate.now()}" readonly>
                            </div>
                        </div>

                        <!-- Book Selection -->
                        <div class="row mb-4">
                            <div class="col-md-12">
                                <label class="form-label">Add Books to Sale</label>
                                <div class="row">
                                    <div class="col-md-4">
                                        <select class="form-select" id="bookSelect">
                                            <option value="">Select Book</option>
                                            <c:forEach var="book" items="${books}">
                                                <option value="${book.bookId}" 
                                                        data-price="${book.price}" 
                                                        data-stock="${book.stockQuantity}">
                                                    ${book.title} - Rs. ${book.price} (Stock: ${book.stockQuantity})
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <div class="col-md-3">
                                        <input type="number" class="form-control" id="quantityInput" 
                                               placeholder="Quantity" min="1" value="1">
                                    </div>
                                    <div class="col-md-3">
                                        <button type="button" class="btn btn-primary" id="addBookBtn">
                                            <i class="fas fa-plus me-2"></i>Add Book
                                        </button>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Selected Books -->
                        <div id="selectedBooks" class="mb-4">
                            <!-- Books will be added here dynamically -->
                        </div>

                        <!-- Sale Summary -->
                        <div class="row mb-4">
                            <div class="col-md-6">
                                <div class="stats-card">
                                    <div class="d-flex justify-content-between align-items-center">
                                        <div>
                                            <div class="stats-number" id="totalItems">0</div>
                                            <div class="stats-label">Total Items</div>
                                        </div>
                                        <div class="stats-icon">
                                            <i class="fas fa-boxes"></i>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="stats-card">
                                    <div class="d-flex justify-content-between align-items-center">
                                        <div>
                                            <div class="stats-number" id="totalAmount">Rs. 0.00</div>
                                            <div class="stats-label">Total Amount</div>
                                        </div>
                                        <div class="stats-icon">
                                            <i class="fas fa-money-bill-wave"></i>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Form Actions -->
                        <div class="d-flex justify-content-end gap-3">
                            <a href="sales" class="btn btn-secondary">
                                <i class="fas fa-times me-2"></i>Cancel
                            </a>
                            <button type="submit" class="btn btn-primary" id="createSaleBtn" disabled>
                                <i class="fas fa-save me-2"></i>Create Sale
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        let selectedBooks = [];
        let totalItems = 0;
        let totalAmount = 0.0;

        document.getElementById('addBookBtn').addEventListener('click', function() {
            console.log('Add Book button clicked');
            const bookSelect = document.getElementById('bookSelect');
            const quantityInput = document.getElementById('quantityInput');
            
            console.log('Book select value:', bookSelect.value);
            console.log('Quantity input value:', quantityInput.value);
            
            if (bookSelect.value === '') {
                alert('Please select a book');
                return;
            }
            
            if (quantityInput.value === '' || quantityInput.value < 1) {
                alert('Please enter a valid quantity');
                return;
            }

            const selectedOption = bookSelect.options[bookSelect.selectedIndex];
            const bookId = bookSelect.value;
            const bookTitle = selectedOption.text.split(' - ')[0];
            const price = parseFloat(selectedOption.dataset.price);
            const stock = parseInt(selectedOption.dataset.stock);
            const quantity = parseInt(quantityInput.value);
            
            console.log('Selected book:', { bookId, bookTitle, price, stock, quantity });

            if (quantity > stock) {
                alert(`Only ${stock} items available in stock for ${bookTitle}`);
                return;
            }

            // Check if book already added
            const existingBook = selectedBooks.find(book => book.bookId === bookId);
            if (existingBook) {
                existingBook.quantity += quantity;
                updateBookDisplay();
            } else {
                selectedBooks.push({
                    bookId: bookId,
                    title: bookTitle,
                    price: price,
                    quantity: quantity
                });
                updateBookDisplay();
            }

            // Reset inputs
            bookSelect.value = '';
            quantityInput.value = 1;
        });

        function updateBookDisplay() {
            console.log('updateBookDisplay called with books:', selectedBooks);
            const container = document.getElementById('selectedBooks');
            container.innerHTML = '';
            
            totalItems = 0;
            totalAmount = 0.0;

            selectedBooks.forEach((book, index) => {
                const bookDiv = document.createElement('div');
                bookDiv.className = 'book-item';
                bookDiv.innerHTML = `
                    <div class="row align-items-center">
                        <div class="col-md-4">
                            <strong>${book.title}</strong>
                        </div>
                        <div class="col-md-2">
                            <span class="text-muted">Rs. ${book.price}</span>
                        </div>
                        <div class="col-md-2">
                            <input type="number" class="form-control" name="quantity" 
                                   value="${book.quantity}" min="1" max="999" 
                                   onchange="updateBookQuantity(${index}, this.value)">
                        </div>
                        <div class="col-md-2">
                            <strong>Rs. <span class="book-total" data-index="${index}">0.00</span></strong>
                        </div>
                        <div class="col-md-2 text-end">
                            <i class="fas fa-trash remove-book" onclick="removeBook(${index})"></i>
                        </div>
                    </div>
                    <input type="hidden" name="bookId" value="${book.bookId}">
                `;
                container.appendChild(bookDiv);

                totalItems += book.quantity;
                totalAmount += (book.price * book.quantity);
            });

            document.getElementById('totalItems').textContent = totalItems;
            document.getElementById('totalAmount').textContent = `Rs. ${totalAmount.toFixed(2)}`;
            
            // Update individual book totals
            selectedBooks.forEach((book, index) => {
                const bookTotalElement = document.querySelector(`.book-total[data-index="${index}"]`);
                if (bookTotalElement) {
                    bookTotalElement.textContent = (book.price * book.quantity).toFixed(2);
                }
            });
            
            // Enable/disable create button
            document.getElementById('createSaleBtn').disabled = selectedBooks.length === 0;
        }

        function updateBookQuantity(index, newQuantity) {
            if (newQuantity > 0) {
                selectedBooks[index].quantity = parseInt(newQuantity);
                updateBookDisplay();
            }
        }

        function removeBook(index) {
            selectedBooks.splice(index, 1);
            updateBookDisplay();
        }

        // Form validation and submission
        document.getElementById('saleForm').addEventListener('submit', function(e) {
            e.preventDefault();
            
            if (selectedBooks.length === 0) {
                alert('Please add at least one book to the sale');
                return;
            }

            if (document.querySelector('select[name="customerId"]').value === '') {
                alert('Please select a customer');
                return;
            }

            // Create a hidden form and submit it traditionally
            const hiddenForm = document.createElement('form');
            hiddenForm.method = 'POST';
            hiddenForm.action = 'sales';
            
            // Add action parameter
            const actionInput = document.createElement('input');
            actionInput.type = 'hidden';
            actionInput.name = 'action';
            actionInput.value = 'create';
            hiddenForm.appendChild(actionInput);
            
            // Add customer and date
            const customerInput = document.createElement('input');
            customerInput.type = 'hidden';
            customerInput.name = 'customerId';
            customerInput.value = document.querySelector('select[name="customerId"]').value;
            hiddenForm.appendChild(customerInput);
            
            const dateInput = document.createElement('input');
            dateInput.type = 'hidden';
            dateInput.name = 'saleDate';
            dateInput.value = document.querySelector('input[name="saleDate"]').value;
            hiddenForm.appendChild(dateInput);
            
            // Add book data
            selectedBooks.forEach((book, index) => {
                const bookIdInput = document.createElement('input');
                bookIdInput.type = 'hidden';
                bookIdInput.name = 'bookId';
                bookIdInput.value = book.bookId;
                hiddenForm.appendChild(bookIdInput);
                
                const quantityInput = document.createElement('input');
                quantityInput.type = 'hidden';
                quantityInput.name = 'quantity';
                quantityInput.value = book.quantity;
                hiddenForm.appendChild(quantityInput);
            });
            
            // Add totals
            const totalAmountInput = document.createElement('input');
            totalAmountInput.type = 'hidden';
            totalAmountInput.name = 'totalAmount';
            totalAmountInput.value = totalAmount;
            hiddenForm.appendChild(totalAmountInput);
            
            const totalItemsInput = document.createElement('input');
            totalItemsInput.type = 'hidden';
            totalItemsInput.name = 'totalItems';
            totalItemsInput.value = totalItems;
            hiddenForm.appendChild(totalItemsInput);
            
            // Submit the form
            document.body.appendChild(hiddenForm);
            hiddenForm.submit();
        });
    </script>
</body>
</html>
