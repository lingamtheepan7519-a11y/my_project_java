<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Stock Management - Pahana Edu</title>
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
        
        .table {
            border-radius: 10px;
            overflow: hidden;
        }
        
        .table th {
            background: linear-gradient(135deg, var(--light-color), #d5dbdb);
            border: none;
            font-weight: 600;
            color: var(--dark-color);
        }
        
        .table td {
            border-color: rgba(0,0,0,0.05);
            vertical-align: middle;
        }
        
        .badge {
            border-radius: 20px;
            padding: 0.5rem 1rem;
            font-weight: 500;
        }
        
        .stats-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 15px;
            padding: 1.5rem;
            margin-bottom: 1rem;
        }
        
        .stats-icon {
            font-size: 2.5rem;
            opacity: 0.8;
        }
        
        .stats-number {
            font-size: 2rem;
            font-weight: bold;
            margin: 0.5rem 0;
        }
        
        .stats-label {
            opacity: 0.9;
            font-size: 0.9rem;
        }
        
        .stock-low {
            color: var(--danger-color);
            font-weight: bold;
        }
        
        .stock-medium {
            color: var(--warning-color);
            font-weight: bold;
        }
        
        .stock-high {
            color: var(--success-color);
            font-weight: bold;
        }
    </style>
</head>
<body>
    <!-- Sidebar -->
    <div class="sidebar" style="width: 280px;">
        <div class="sidebar-header">
            <a href="dashboard.jsp" class="sidebar-brand">
                <i class="fas fa-graduation-cap me-2"></i>Pahana Edu
            </a>
        </div>
        <nav class="nav flex-column">
            <a class="nav-link" href="dashboard.jsp">
                <i class="fas fa-tachometer-alt me-2"></i>Dashboard
            </a>
            <a class="nav-link" href="customers">
                <i class="fas fa-users me-2"></i>Customers
            </a>
            <a class="nav-link" href="books">
                <i class="fas fa-book me-2"></i>Books
            </a>
            <a class="nav-link" href="sales?action=list">
                <i class="fas fa-shopping-cart me-2"></i>Sales
            </a>
            <a class="nav-link active" href="stock?action=list">
                <i class="fas fa-boxes me-2"></i>Stock
            </a>
            <a class="nav-link" href="suppliers?action=list">
                <i class="fas fa-truck me-2"></i>Suppliers
            </a>
            <a class="nav-link" href="employees?action=list">
                <i class="fas fa-user-tie me-2"></i>Employees
            </a>
            <a class="nav-link" href="orders?action=list">
                <i class="fas fa-clipboard-list me-2"></i>Orders
            </a>
            

        </nav>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <div class="container-fluid">
            <!-- Header -->
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h1 class="text-white">
                    <i class="fas fa-boxes me-3"></i>Stock Management
                </h1>
            </div>

            <!-- Stats Cards -->
            <div class="row mb-4">
                <div class="col-md-3">
                    <div class="stats-card">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="stats-number">${stockList.size()}</div>
                                <div class="stats-label">Total Books</div>
                            </div>
                            <div class="stats-icon">
                                <i class="fas fa-book"></i>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-3">
                    <div class="stats-card">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="stats-number">${totalStock}</div>
                                <div class="stats-label">Total Stock</div>
                            </div>
                            <div class="stats-icon">
                                <i class="fas fa-boxes"></i>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-3">
                    <div class="stats-card">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="stats-number">${lowStock}</div>
                                <div class="stats-label">Low Stock</div>
                            </div>
                            <div class="stats-icon">
                                <i class="fas fa-exclamation-triangle"></i>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-3">
                    <div class="stats-card">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="stats-number">${outOfStock}</div>
                                <div class="stats-label">Out of Stock</div>
                            </div>
                            <div class="stats-icon">
                                <i class="fas fa-times-circle"></i>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Stock Table -->
            <div class="card">
                <div class="card-header">
                    <h4 class="mb-0">
                        <i class="fas fa-list me-2"></i>Stock Levels
                    </h4>
                </div>
                <div class="card-body">
                    <c:if test="${not empty message}">
                        <div class="alert alert-success alert-dismissible fade show" role="alert">
                            <i class="fas fa-check-circle me-2"></i>${message}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <i class="fas fa-exclamation-circle me-2"></i>${error}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>

                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>Book ID</th>
                                    <th>Book Title</th>
                                    <th>Current Stock</th>
                                    <th>Status</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                                                    <c:forEach var="stock" items="${stockList}">
                                        <c:set var="book" value="${null}" />
                                        <c:forEach var="b" items="${books}">
                                            <c:if test="${b.bookId eq stock.bookId}">
                                                <c:set var="book" value="${b}" />
                                            </c:if>
                                        </c:forEach>
                                        <tr>
                                        <td>
                                            <span class="badge bg-primary">${stock.bookId}</span>
                                        </td>
                                        <td>
                                            <c:if test="${book != null}">
                                                <strong>${book.title}</strong><br>
                                                <small class="text-muted">by ${book.author}</small>
                                            </c:if>
                                        </td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${stock.quantity == 0}">
                                                    <span class="stock-low">${stock.quantity}</span>
                                                </c:when>
                                                <c:when test="${stock.quantity < 10}">
                                                    <span class="stock-medium">${stock.quantity}</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="stock-high">${stock.quantity}</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${stock.quantity == 0}">
                                                    <span class="badge bg-danger">Out of Stock</span>
                                                </c:when>
                                                <c:when test="${stock.quantity < 10}">
                                                    <span class="badge bg-warning">Low Stock</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="badge bg-success">In Stock</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td>
                                            <a href="stock?action=update&bookId=${stock.bookId}" 
                                               class="btn btn-sm btn-outline-primary">
                                                <i class="fas fa-edit"></i>
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty stockList}">
                                    <tr>
                                        <td colspan="5" class="text-center text-muted py-4">
                                            <i class="fas fa-boxes fa-3x mb-3"></i>
                                            <p>No stock records found</p>
                                        </td>
                                    </tr>
                                </c:if>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
