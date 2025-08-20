<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pahana Edu - Bill</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .sidebar {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            color: white;
        }
        .sidebar .nav-link {
            color: rgba(255,255,255,0.8);
            padding: 15px 20px;
            border-radius: 10px;
            margin: 5px 0;
            transition: all 0.3s ease;
        }
        .sidebar .nav-link:hover,
        .sidebar .nav-link.active {
            color: white;
            background: rgba(255,255,255,0.1);
            transform: translateX(5px);
        }
        .sidebar .nav-link i {
            width: 25px;
            margin-right: 10px;
        }
        .main-content {
            background: #f8f9fa;
            min-height: 100vh;
        }
        .card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
        }
        .bill-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px;
            border-radius: 15px 15px 0 0;
        }
        .bill-body {
            padding: 30px;
        }
        .bill-row {
            display: flex;
            justify-content: space-between;
            padding: 10px 0;
            border-bottom: 1px solid #eee;
        }
        .bill-row:last-child {
            border-bottom: none;
            font-weight: bold;
            font-size: 1.2em;
        }
        .print-btn {
            background: linear-gradient(135deg, #28a745 0%, #20c997 100%);
            border: none;
            border-radius: 10px;
            padding: 12px 30px;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        .print-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(40, 167, 69, 0.4);
        }
        @media print {
            .sidebar, .no-print { display: none; }
            .main-content { margin: 0; padding: 0; }
            .bill-card { box-shadow: none; }
        }
    </style>
</head>
<body>
    <div class="container-fluid">
        <div class="row">
            <!-- Sidebar -->
            <div class="col-md-3 col-lg-2 px-0">
                <div class="sidebar p-3">
                    <div class="text-center mb-4">
                        <i class="fas fa-book-open fa-2x mb-2"></i>
                        <h5>Pahana Edu</h5>
                        <small>Billing System</small>
                    </div>
                    
                    <nav class="nav flex-column">
                        <a class="nav-link" href="dashboard.jsp">
                            <i class="fas fa-tachometer-alt"></i>Dashboard
                        </a>
                        <a class="nav-link" href="customers">
                            <i class="fas fa-users"></i>Customers
                        </a>
                        <a class="nav-link" href="books.jsp">
                            <i class="fas fa-book"></i>Books
                        </a>
                        <a class="nav-link active" href="billing.jsp">
                            <i class="fas fa-file-invoice"></i>Billing
                        </a>

                        <a class="nav-link" href="logout">
                            <i class="fas fa-sign-out-alt"></i>Logout
                        </a>
                    </nav>
                </div>
            </div>
            
            <!-- Main Content -->
            <div class="col-md-9 col-lg-10">
                <div class="main-content p-4">
                    <div class="d-flex justify-content-between align-items-center mb-4">
                        <h2><i class="fas fa-file-invoice me-2"></i>Bill Details</h2>
                        <div class="no-print">
                            <button class="btn btn-success print-btn me-2" onclick="window.print()">
                                <i class="fas fa-print me-2"></i>Print Bill
                            </button>
                            <a href="billing.jsp" class="btn btn-outline-primary">
                                <i class="fas fa-arrow-left me-2"></i>Back to Billing
                            </a>
                        </div>
                    </div>
                    
                    <!-- Messages -->
                    <c:if test="${not empty message}">
                        <div class="alert alert-success alert-dismissible fade show" role="alert">
                            <i class="fas fa-check-circle me-2"></i>${message}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    
                    <!-- Bill Card -->
                    <div class="card bill-card">
                        <div class="bill-header text-center">
                            <h1 class="mb-2"><i class="fas fa-book-open me-3"></i>Pahana Edu</h1>
                            <p class="mb-1">Leading Bookshop in Colombo City</p>
                            <p class="mb-0">123 Education Street, Colombo 03, Sri Lanka</p>
                        </div>
                        
                        <div class="bill-body">
                            <div class="row mb-4">
                                <div class="col-md-6">
                                    <h5 class="text-primary mb-3">Customer Information</h5>
                                    <div class="bill-row">
                                        <span><strong>Account Number:</strong></span>
                                        <span>${customer.accountNumber}</span>
                                    </div>
                                    <div class="bill-row">
                                        <span><strong>Name:</strong></span>
                                        <span>${customer.name}</span>
                                    </div>
                                    <div class="bill-row">
                                        <span><strong>Address:</strong></span>
                                        <span>${customer.address}</span>
                                    </div>
                                    <div class="bill-row">
                                        <span><strong>Telephone:</strong></span>
                                        <span>${customer.telephoneNumber}</span>
                                    </div>
                                </div>
                                
                                <div class="col-md-6">
                                    <h5 class="text-primary mb-3">Bill Information</h5>
                                    <div class="bill-row">
                                        <span><strong>Bill Date:</strong></span>
                                        <span>${java.time.LocalDate.now()}</span>
                                    </div>
                                    <div class="bill-row">
                                        <span><strong>Bill Number:</strong></span>
                                        <span>BILL-${customer.accountNumber}-${System.currentTimeMillis() % 10000}</span>
                                    </div>
                                    <div class="bill-row">
                                        <span><strong>Generated By:</strong></span>
                                        <span>${sessionScope.username}</span>
                                    </div>
                                </div>
                            </div>
                            
                            <hr class="my-4">
                            
                            <div class="row mb-4">
                                <div class="col-12">
                                    <h5 class="text-primary mb-3">Billing Details</h5>
                                    <div class="table-responsive">
                                        <table class="table table-bordered">
                                            <thead class="table-dark">
                                                <tr>
                                                    <th>Description</th>
                                                    <th class="text-center">Units</th>
                                                    <th class="text-center">Rate (Rs.)</th>
                                                    <th class="text-center">Amount (Rs.)</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <tr>
                                                    <td>Units Consumed</td>
                                                    <td class="text-center">${units}</td>
                                                    <td class="text-center">15.00</td>
                                                    <td class="text-center">${amount}</td>
                                                </tr>
                                            </tbody>
                                        </table>
                                    </div>
                                </div>
                            </div>
                            
                            <div class="row">
                                <div class="col-md-6 offset-md-6">
                                    <div class="bill-row">
                                        <span><strong>Subtotal:</strong></span>
                                        <span>Rs. ${amount}</span>
                                    </div>
                                    <div class="bill-row">
                                        <span><strong>Tax (0%):</strong></span>
                                        <span>Rs. 0.00</span>
                                    </div>
                                    <div class="bill-row">
                                        <span><strong>Total Amount:</strong></span>
                                        <span>Rs. ${amount}</span>
                                    </div>
                                </div>
                            </div>
                            
                            <hr class="my-4">
                            
                            <div class="row">
                                <div class="col-12">
                                    <div class="alert alert-info">
                                        <h6 class="mb-2"><i class="fas fa-info-circle me-2"></i>Payment Information</h6>
                                        <p class="mb-1"><strong>Payment Due:</strong> Upon receipt</p>
                                        <p class="mb-1"><strong>Payment Method:</strong> Cash, Bank Transfer, or Check</p>
                                        <p class="mb-0"><strong>Contact:</strong> +94 11 234 5678 | info@pahanaedu.lk</p>
                                    </div>
                                </div>
                            </div>
                            
                            <div class="text-center mt-4">
                                <small class="text-muted">
                                    Thank you for choosing Pahana Edu!<br>
                                    This is a computer generated bill. No signature required.
                                </small>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
