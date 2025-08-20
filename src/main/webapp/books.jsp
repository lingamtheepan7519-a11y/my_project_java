<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Management - Pahana Edu</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #2c5530;
            --secondary-color: #4a7c59;
            --accent-color: #8fbc8f;
            --text-color: #2c3e50;
            --light-bg: #f8f9fa;
            --border-color: #dee2e6;
        }

        body {
            font-family: 'Palatino', 'Georgia', serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            color: var(--text-color);
        }

        .sidebar {
            background: linear-gradient(180deg, var(--primary-color) 0%, var(--secondary-color) 100%);
            min-height: 100vh;
            box-shadow: 4px 0 20px rgba(0, 0, 0, 0.1);
            position: relative;
            overflow: hidden;
        }
        
        .sidebar::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><defs><pattern id="grain" width="100" height="100" patternUnits="userSpaceOnUse"><circle cx="25" cy="25" r="1" fill="rgba(255,255,255,0.1)"/><circle cx="75" cy="75" r="1" fill="rgba(255,255,255,0.1)"/><circle cx="50" cy="10" r="0.5" fill="rgba(255,255,255,0.1)"/></pattern></defs><rect width="100" height="100" fill="url(%23grain)"/></svg>');
            opacity: 0.3;
        }
        
        .brand-section {
            padding: 2rem 1rem;
            text-align: center;
            border-bottom: 2px solid rgba(255, 255, 255, 0.2);
            position: relative;
            z-index: 1;
        }
        
        .brand-logo {
            font-size: 2.5rem;
            color: var(--accent-color);
            margin-bottom: 0.5rem;
            text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
        }
        
        .brand-name {
            color: white;
            font-size: 1.5rem;
            font-weight: bold;
            font-family: 'Brush Script MT', cursive;
            text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.5);
        }
        
        .nav-item {
            margin: 0.5rem 0;
            position: relative;
            z-index: 1;
        }
        
        .nav-link {
            color: rgba(255, 255, 255, 0.9) !important;
            padding: 1rem 1.5rem;
            border-radius: 0 25px 25px 0;
            transition: all 0.3s ease;
            border-left: 4px solid transparent;
            font-weight: 500;
        }
        
        .nav-link:hover {
            background: rgba(255, 255, 255, 0.15);
            color: white !important;
            border-left-color: var(--accent-color);
            transform: translateX(5px);
        }
        
        .nav-link.active {
            background: rgba(255, 255, 255, 0.2);
            border-left-color: var(--accent-color);
            color: white !important;
        }
        
        .user-info {
            background: rgba(255, 255, 255, 0.1);
            border-radius: 10px;
            padding: 1rem;
            margin: 1rem 0;
            text-align: center;
            color: white;
        }
        
        .user-avatar {
            width: 50px;
            height: 50px;
            border-radius: 50%;
            background: var(--accent-color);
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 0.5rem;
            font-size: 1.5rem;
            color: white;
        }
        
        .logout-btn {
            position: absolute;
            bottom: 2rem;
            left: 1rem;
            right: 1rem;
            z-index: 1;
        }

        .main-content {
            background: rgba(255,255,255,0.95);
            border-radius: 20px;
            margin: 20px;
            padding: 30px;
            box-shadow: 0 20px 40px rgba(0,0,0,0.1);
            backdrop-filter: blur(10px);
        }

        .page-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px;
            border-radius: 15px;
            margin-bottom: 30px;
            position: relative;
            overflow: hidden;
        }

        .page-header::before {
            content: '';
            position: absolute;
            top: -50%;
            left: -50%;
            width: 200%;
            height: 200%;
            background: linear-gradient(45deg, transparent, rgba(255,255,255,0.1), transparent);
            animation: shimmer 3s infinite;
        }

        @keyframes shimmer {
            0% { transform: translateX(-100%) translateY(-100%) rotate(45deg); }
            100% { transform: translateX(100%) translateY(100%) rotate(45deg); }
        }

        .page-header h1 {
            font-size: 2.5rem;
            font-weight: 700;
            margin: 0;
            position: relative;
            z-index: 1;
        }

        .page-header p {
            font-size: 1.1rem;
            margin: 10px 0 0 0;
            opacity: 0.9;
            position: relative;
            z-index: 1;
        }

        .action-bar {
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
            padding: 20px;
            border-radius: 15px;
            margin-bottom: 25px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }

        .btn-primary {
            background: linear-gradient(135deg, var(--primary-color) 0%, var(--secondary-color) 100%);
            border: none;
            padding: 12px 25px;
            border-radius: 25px;
            font-weight: 600;
            transition: all 0.3s ease;
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }

        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(0,0,0,0.3);
        }

        .search-section {
            background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
            padding: 20px;
            border-radius: 15px;
            margin-bottom: 25px;
        }

        .form-control {
            border: 2px solid var(--border-color);
            border-radius: 10px;
            padding: 12px 15px;
            font-size: 1rem;
            transition: all 0.3s ease;
        }

        .form-control:focus {
            border-color: var(--accent-color);
            box-shadow: 0 0 0 0.2rem rgba(143, 188, 143, 0.25);
        }

        .table {
            background: white;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }

        .table thead th {
            background: linear-gradient(135deg, var(--primary-color) 0%, var(--secondary-color) 100%);
            color: white;
            border: none;
            padding: 15px;
            font-weight: 600;
        }

        .table tbody tr {
            transition: all 0.3s ease;
        }

        .table tbody tr:hover {
            background: rgba(143, 188, 143, 0.1);
            transform: scale(1.01);
        }

        .table tbody td {
            padding: 15px;
            border: none;
            border-bottom: 1px solid var(--border-color);
        }

        .btn-sm {
            padding: 8px 15px;
            border-radius: 20px;
            font-size: 0.9rem;
            font-weight: 600;
        }

        .btn-edit {
            background: linear-gradient(135deg, #ffecd2 0%, #fcb69f 100%);
            color: #d63031;
            border: none;
        }

        .btn-delete {
            background: linear-gradient(135deg, #ff9a9e 0%, #fecfef 100%);
            color: #e84393;
            border: none;
        }

        .modal-content {
            border-radius: 20px;
            border: none;
            box-shadow: 0 20px 40px rgba(0,0,0,0.2);
        }

        .modal-header {
            background: linear-gradient(135deg, var(--primary-color) 0%, var(--secondary-color) 100%);
            color: white;
            border-radius: 20px 20px 0 0;
            border: none;
        }

        .modal-body {
            padding: 30px;
        }

        .form-label {
            font-weight: 600;
            color: var(--text-color);
            margin-bottom: 8px;
        }

        .alert {
            border-radius: 15px;
            border: none;
            padding: 15px 20px;
        }

        .alert-success {
            background: linear-gradient(135deg, #d4edda 0%, #c3e6cb 100%);
            color: #155724;
        }

        .alert-danger {
            background: linear-gradient(135deg, #f8d7da 0%, #f5c6cb 100%);
            color: #721c24;
        }
    </style>
</head>
<body>
    <div class="container-fluid">
        <div class="row">
            <!-- Sidebar -->
            <div class="col-md-3 col-lg-2 px-0">
                <div class="sidebar">
                    <div class="brand-section">
                        <div class="brand-logo">
                            <i class="fas fa-book-open"></i>
                        </div>
                        <div class="brand-name">Pahana Edu</div>
                    </div>
                    
                    <nav class="nav flex-column mt-4">
                        <div class="nav-item">
                            <a class="nav-link" href="dashboard.jsp">
                                <i class="fas fa-tachometer-alt me-2"></i>
                                Dashboard
                            </a>
                        </div>
                        
                        <!-- Role-based navigation -->
                        <c:if test="${sessionScope.user.role == 'ADMIN' || sessionScope.user.role == 'EMPLOYEE'}">
                            <div class="nav-item">
                                <a class="nav-link" href="customers">
                                    <i class="fas fa-users me-2"></i>
                                    Customers
                                </a>
                            </div>
                        </c:if>
                        
                        <div class="nav-item">
                            <a class="nav-link active" href="books">
                                <i class="fas fa-book me-2"></i>
                                Books
                            </a>
                        </div>
                        
                        <c:if test="${sessionScope.user.role == 'ADMIN' || sessionScope.user.role == 'EMPLOYEE'}">
                            <div class="nav-item">
                                <a class="nav-link" href="sales?action=list">
                                    <i class="fas fa-shopping-cart me-2"></i>
                                    Sales
                                </a>
                            </div>
                            <div class="nav-item">
                                <a class="nav-link" href="stock?action=list">
                                    <i class="fas fa-boxes me-2"></i>
                                    Stock
                                </a>
                            </div>
                        </c:if>
                        
                        <c:if test="${sessionScope.user.role == 'ADMIN'}">
                            <div class="nav-item">
                                <a class="nav-link" href="suppliers?action=list">
                                    <i class="fas fa-truck me-2"></i>
                                    Suppliers
                                </a>
                            </div>
                            <div class="nav-item">
                                <a class="nav-link" href="employees?action=list">
                                    <i class="fas fa-user-tie me-2"></i>
                                    Employees
                                </a>
                            </div>
                        </c:if>
                        
                        <c:if test="${sessionScope.user.role == 'ADMIN' || sessionScope.user.role == 'EMPLOYEE'}">
                            <div class="nav-item">
                                <a class="nav-link" href="orders?action=list">
                                    <i class="fas fa-shopping-bag me-2"></i>
                                    Orders
                                </a>
                            </div>
                            <div class="nav-item">
                                
                            </div>
                        </c:if>

                    </nav>
                    
                    <div class="user-info">
                        <div class="user-avatar">
                            <i class="fas fa-user"></i>
                        </div>
                        <div>Welcome, ${sessionScope.username}</div>
                        <small>${sessionScope.role}</small>
                    </div>
                    
                    <div class="logout-btn">
                        <a href="logout" class="btn btn-outline-light w-100">
                            <i class="fas fa-sign-out-alt me-2"></i>
                            Logout
                        </a>
                    </div>
                </div>
            </div>

            <!-- Main Content -->
            <div class="col-md-9 col-lg-10">
                <div class="main-content">
                    <!-- Page Header -->
                    <div class="page-header">
                        <h1><i class="fas fa-book me-3"></i>Book Management</h1>
                        <p>Manage your book inventory with ease and efficiency</p>
                    </div>

                    <!-- Action Bar -->
                    <div class="action-bar">
                        <div class="row align-items-center">
                            <div class="col-md-6">
                                <c:if test="${sessionScope.user.role == 'ADMIN'}">
                                    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addBookModal">
                                        <i class="fas fa-plus me-2"></i>Add New Book
                                    </button>
                                </c:if>
                            </div>
                            <div class="col-md-6 text-md-end">
                                <span class="text-white fw-bold">
                                    <i class="fas fa-book me-2"></i>
                                    Total Books: ${books.size()}
                                </span>
                            </div>
                        </div>
                    </div>

                    <!-- Search Section -->
                    <div class="search-section">
                        <form action="books" method="get" class="row g-3">
                            <input type="hidden" name="action" value="search">
                            <div class="col-md-8">
                                <input type="text" class="form-control" name="query" 
                                       placeholder="Search books by title, author, or category..." 
                                       value="${searchQuery}">
                            </div>
                            <div class="col-md-4">
                                <button type="submit" class="btn btn-primary w-100">
                                    <i class="fas fa-search me-2"></i>Search
                                </button>
                            </div>
                        </form>
                    </div>

                    <!-- Messages -->
                    <c:if test="${not empty message}">
                        <div class="alert alert-success alert-dismissible fade show" role="alert">
                            <i class="fas fa-check-circle me-2"></i>${message}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <i class="fas fa-exclamation-triangle me-2"></i>${error}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>

                    <!-- Books Table -->
                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>Book ID</th>
                                    <th>Title</th>
                                    <th>Author</th>
                                    <th>Category</th>
                                    <th>Price (Rs.)</th>
                                    <th>Publisher</th>
                                    <th>Year</th>
                                    <th>Stock</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="book" items="${books}">
                                    <tr>
                                        <td><strong>${book.bookId}</strong></td>
                                        <td>${book.title}</td>
                                        <td>${book.author}</td>
                                        <td><span class="badge bg-primary">${book.category}</span></td>
                                        <td><strong>Rs. ${book.price}</strong></td>
                                        <td>${book.publisher}</td>
                                        <td>${book.publisherYear}</td>
                                        <td>
                                            <span class="badge ${book.stockQuantity > 10 ? 'bg-success' : book.stockQuantity > 5 ? 'bg-warning' : 'bg-danger'}">
                                                ${book.stockQuantity}
                                            </span>
                                        </td>
                                        <td>
                                            <c:if test="${sessionScope.user.role == 'ADMIN'}">
                                                <button class="btn btn-edit btn-sm me-2" 
                                                        onclick="editBook('${book.bookId}', '${book.title}', '${book.author}', '${book.category}', ${book.price}, '${book.publisher}', ${book.publisherYear}, ${book.stockQuantity})">
                                                    <i class="fas fa-edit"></i>
                                                </button>
                                                <button class="btn btn-delete btn-sm" 
                                                        onclick="deleteBook('${book.bookId}')">
                                                    <i class="fas fa-trash"></i>
                                                </button>
                                            </c:if>
                                            <c:if test="${sessionScope.user.role != 'ADMIN'}">
                                                <span class="text-muted">View Only</span>
                                            </c:if>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Add Book Modal -->
    <div class="modal fade" id="addBookModal" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">
                        <i class="fas fa-plus me-2"></i>Add New Book
                    </h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <form action="books" method="post">
                    <input type="hidden" name="action" value="add">
                    <div class="modal-body">
                        <div class="row g-3">
                            <div class="col-md-6">
                                <label class="form-label">Title *</label>
                                <input type="text" class="form-control" name="title" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Author *</label>
                                <input type="text" class="form-control" name="author" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Category *</label>
                                <select class="form-control" name="category" required>
                                    <option value="">Select Category</option>
                                    <option value="FICTION">Fiction</option>
                                    <option value="NON_FICTION">Non-Fiction</option>
                                    <option value="SCIENCE">Science</option>
                                    <option value="HISTORY">History</option>
                                    <option value="LITERATURE">Literature</option>
                                    <option value="TECHNOLOGY">Technology</option>
                                    <option value="OTHER">Other</option>
                                </select>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Price (Rs.) *</label>
                                <input type="number" class="form-control" name="price" step="0.01" min="0" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Publisher *</label>
                                <input type="text" class="form-control" name="publisher" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Publisher Year *</label>
                                <input type="number" class="form-control" name="publisherYear" min="1900" max="2030" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Stock Quantity *</label>
                                <input type="number" class="form-control" name="stockQuantity" min="0" required>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary">
                            <i class="fas fa-save me-2"></i>Add Book
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- Edit Book Modal -->
    <div class="modal fade" id="editBookModal" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">
                        <i class="fas fa-edit me-2"></i>Edit Book
                    </h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <form action="books" method="post">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="bookId" id="editBookId">
                    <div class="modal-body">
                        <div class="row g-3">
                            <div class="col-md-6">
                                <label class="form-label">Title *</label>
                                <input type="text" class="form-control" name="title" id="editTitle" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Author *</label>
                                <input type="text" class="form-control" name="author" id="editAuthor" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Category *</label>
                                <select class="form-control" name="category" id="editCategory" required>
                                    <option value="FICTION">Fiction</option>
                                    <option value="NON_FICTION">Non-Fiction</option>
                                    <option value="SCIENCE">Science</option>
                                    <option value="HISTORY">History</option>
                                    <option value="LITERATURE">Literature</option>
                                    <option value="TECHNOLOGY">Technology</option>
                                    <option value="OTHER">Other</option>
                                </select>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Price (Rs.) *</label>
                                <input type="number" class="form-control" name="price" id="editPrice" step="0.01" min="0" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Publisher *</label>
                                <input type="text" class="form-control" name="publisher" id="editPublisher" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Publisher Year *</label>
                                <input type="number" class="form-control" name="publisherYear" id="editPublisherYear" min="1900" max="2030" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Stock Quantity *</label>
                                <input type="number" class="form-control" name="stockQuantity" id="editStockQuantity" min="0" required>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary">
                            <i class="fas fa-save me-2"></i>Update Book
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function editBook(bookId, title, author, category, price, publisher, publisherYear, stockQuantity) {
            document.getElementById('editBookId').value = bookId;
            document.getElementById('editTitle').value = title;
            document.getElementById('editAuthor').value = author;
            document.getElementById('editCategory').value = category;
            document.getElementById('editPrice').value = price;
            document.getElementById('editPublisher').value = publisher;
            document.getElementById('editPublisherYear').value = publisherYear;
            document.getElementById('editStockQuantity').value = stockQuantity;
            
            new bootstrap.Modal(document.getElementById('editBookModal')).show();
        }

        function deleteBook(bookId) {
            if (confirm('Are you sure you want to delete this book?')) {
                window.location.href = 'books?action=delete&id=' + bookId;
            }
        }

        // Auto-hide alerts after 5 seconds
        setTimeout(function() {
            const alerts = document.querySelectorAll('.alert');
            alerts.forEach(alert => {
                const bsAlert = new bootstrap.Alert(alert);
                bsAlert.close();
            });
        }, 5000);
    </script>
</body>
</html>
