<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Pahana Edu</title>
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
        
        .main-content {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 20px;
            margin: 20px;
            padding: 30px;
            box-shadow: 0 20px 40px rgba(0,0,0,0.1);
            backdrop-filter: blur(10px);
        }
        
        .welcome-banner {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border-radius: 20px;
            padding: 2rem;
            color: white;
            margin-bottom: 2rem;
            position: relative;
            overflow: hidden;
        }
        
        .welcome-banner::before {
            content: '';
            position: absolute;
            top: -50%;
            right: -50%;
            width: 200%;
            height: 200%;
            background: radial-gradient(circle, rgba(255,255,255,0.1) 0%, transparent 70%);
            animation: rotate 20s linear infinite;
        }
        
        @keyframes rotate {
            from { transform: rotate(0deg); }
            to { transform: rotate(360deg); }
        }
        
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1.5rem;
            margin-bottom: 2rem;
        }
        
        .stat-card {
            background: white;
            border-radius: 15px;
            padding: 1.5rem;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            border-left: 5px solid var(--primary-color);
            transition: all 0.3s ease;
            position: relative;
            overflow: hidden;
        }
        
        .stat-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 3px;
            background: linear-gradient(90deg, var(--primary-color), var(--secondary-color));
        }
        
        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
        }
        
        .stat-icon {
            font-size: 2.5rem;
            color: var(--primary-color);
            margin-bottom: 1rem;
        }
        
        .stat-number {
            font-size: 2rem;
            font-weight: bold;
            color: var(--text-dark);
            margin-bottom: 0.5rem;
        }
        
        .stat-label {
            color: var(--text-light);
            font-size: 0.9rem;
            text-transform: uppercase;
            letter-spacing: 1px;
        }
        
        .quick-actions {
            background: white;
            border-radius: 20px;
            padding: 2rem;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        }
        
        .action-btn {
            background: linear-gradient(45deg, var(--primary-color), var(--secondary-color));
            color: white;
            border: none;
            border-radius: 15px;
            padding: 1rem 1.5rem;
            margin: 0.5rem;
            transition: all 0.3s ease;
            text-decoration: none;
            display: inline-block;
            font-weight: 500;
        }
        
        .action-btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 10px 25px rgba(139, 69, 19, 0.4);
            color: white;
            text-decoration: none;
        }
        
        .logout-btn {
            position: absolute;
            bottom: 2rem;
            left: 1rem;
            right: 1rem;
            z-index: 1;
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
                            <a class="nav-link active" href="dashboard.jsp">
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
                                <a class="nav-link" href="books">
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
                                    <i class="fas fa-clipboard-list me-2"></i>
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
                        <small>Role: ${sessionScope.role}</small>
                        <!-- Debug info -->
                        <div style="font-size: 10px; color: #ccc;">
                            Debug: User object role = ${sessionScope.user.role}
                        </div>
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
                    <div class="welcome-banner">
                        <div class="row align-items-center">
                            <div class="col-md-8">
                                <h1 class="display-4 mb-3">
                                    <i class="fas fa-sun me-3"></i>
                                    Good ${sessionScope.timeOfDay}, ${sessionScope.username}!
                                </h1>
                                <p class="lead mb-0">
                                    Welcome to your Pahana Edu Bookshop Management Dashboard. 
                                    Let's make today productive!
                                </p>
                            </div>
                            <div class="col-md-4 text-end">
                                <i class="fas fa-chart-line" style="font-size: 4rem; opacity: 0.3;"></i>
                            </div>
                        </div>
                    </div>
                    
                    <div class="stats-grid">
                        <div class="stat-card">
                            <div class="stat-icon">
                                <i class="fas fa-users"></i>
                            </div>
                            <div class="stat-number">${customerCount}</div>
                            <div class="stat-label">Total Customers</div>
                        </div>
                        
                        <div class="stat-card">
                            <div class="stat-icon">
                                <i class="fas fa-book"></i>
                            </div>
                            <div class="stat-number">${bookCount}</div>
                            <div class="stat-label">Total Books</div>
                        </div>
                        
                        <div class="stat-card">
                            <div class="stat-icon">
                                <i class="fas fa-receipt"></i>
                            </div>
                            <div class="stat-number">${billCount}</div>
                            <div class="stat-label">Bills Generated</div>
                        </div>
                        
                        <div class="stat-card">
                            <div class="stat-icon">
                                <i class="fas fa-coins"></i>
                            </div>
                            <div class="stat-number">Rs. ${totalRevenue}</div>
                            <div class="stat-label">Total Revenue</div>
                        </div>
                    </div>
                    
                    <div class="quick-actions">
                        <h3 class="mb-4">
                            <i class="fas fa-bolt me-2 text-warning"></i>
                            Quick Actions
                        </h3>
                        <div class="text-center">
                            <a href="customers" class="action-btn">
                                <i class="fas fa-user-plus me-2"></i>
                                Add Customer
                            </a>
                            <a href="books.jsp" class="action-btn">
                                <i class="fas fa-book me-2"></i>
                                Manage Books
                            </a>


                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Add time-based greeting
        const hour = new Date().getHours();
        let timeOfDay = 'Morning';
        if (hour >= 12 && hour < 17) timeOfDay = 'Afternoon';
        else if (hour >= 17) timeOfDay = 'Evening';
        
        document.addEventListener('DOMContentLoaded', function() {
            // Update greeting
            const greetingElement = document.querySelector('.display-4');
            if (greetingElement) {
                greetingElement.innerHTML = greetingElement.innerHTML.replace('${sessionScope.timeOfDay}', timeOfDay);
            }
            
            // Add hover effects to stat cards
            const statCards = document.querySelectorAll('.stat-card');
            statCards.forEach(card => {
                card.addEventListener('mouseenter', function() {
                    this.style.transform = 'translateY(-5px) scale(1.02)';
                });
                
                card.addEventListener('mouseleave', function() {
                    this.style.transform = 'translateY(0) scale(1)';
                });
            });
        });
    </script>
</body>
</html>
