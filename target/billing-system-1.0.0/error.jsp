<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Pahana Edu</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .error-card {
            background: white;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.1);
            padding: 40px;
            text-align: center;
            max-width: 500px;
        }
        .error-icon {
            font-size: 5rem;
            color: #dc3545;
            margin-bottom: 20px;
        }
        .btn-home {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            border-radius: 10px;
            padding: 12px 30px;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        .btn-home:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-8 col-lg-6">
                <div class="error-card">
                    <div class="error-icon">
                        <i class="fas fa-exclamation-triangle"></i>
                    </div>
                    
                    <h2 class="text-danger mb-3">Oops! Something went wrong</h2>
                    
                    <p class="text-muted mb-4">
                        We're sorry, but an error occurred while processing your request. 
                        Please try again or contact support if the problem persists.
                    </p>
                    
                    <div class="alert alert-info mb-4">
                        <strong>Error Details:</strong><br>
                        <% if (request.getAttribute("javax.servlet.error.status_code") != null) { %>
                            Status Code: <%= request.getAttribute("javax.servlet.error.status_code") %><br>
                        <% } %>
                        <% if (request.getAttribute("javax.servlet.error.message") != null) { %>
                            Message: <%= request.getAttribute("javax.servlet.error.message") %>
                        <% } %>
                    </div>
                    
                    <div class="d-grid gap-2">
                        <a href="login.jsp" class="btn btn-primary btn-home">
                            <i class="fas fa-home me-2"></i>Go to Login
                        </a>
                        <button class="btn btn-outline-secondary" onclick="history.back()">
                            <i class="fas fa-arrow-left me-2"></i>Go Back
                        </button>
                    </div>
                    
                    <div class="mt-4">
                        <small class="text-muted">
                            If you continue to experience issues, please contact the system administrator.
                        </small>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
