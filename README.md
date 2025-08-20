# Pahana Edu Billing System

A comprehensive web-based billing system for Pahana Edu bookshop in Colombo City, built with Java Servlets, JSP, and modern web technologies.

## Features

### 🔐 User Authentication
- Secure login system with username/password
- Session management
- Role-based access control

### 👥 Customer Management
- Add new customer accounts
- Edit customer information
- Delete customer records
- View customer details and history
- Unique account number assignment

### 📦 Item Management
- Add/Update/Delete item information
- Categorize items (Books, Stationery, Electronics, Other)
- Manage inventory quantities
- Search functionality

### 💰 Billing System
- Calculate bills based on units consumed
- Rate: Rs. 15 per unit
- Automatic bill generation and storage
- Customer billing history

### 📊 Dashboard
- Overview of system statistics
- Quick access to main functions
- Recent activity tracking

### ❓ Help Section
- Comprehensive user guide
- Step-by-step instructions
- Troubleshooting guide

## Technology Stack

- **Backend:** Java Servlets, JSP
- **Frontend:** HTML5, CSS3, JavaScript, Bootstrap 5
- **Data Storage:** Text files (customers.txt, items.txt, users.txt)
- **Build Tool:** Maven
- **Server:** Apache Tomcat

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/pahanaedu/
│   │       ├── model/
│   │       │   ├── Customer.java
│   │       │   ├── Item.java
│   │       │   └── User.java
│   │       ├── service/
│   │       │   ├── AuthService.java
│   │       │   ├── CustomerService.java
│   │       │   └── ItemService.java
│   │       └── servlet/
│   │           ├── LoginServlet.java
│   │           ├── CustomerServlet.java
│   │           └── ItemServlet.java
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml
│       ├── login.jsp
│       ├── dashboard.jsp
│       ├── customers.jsp
│       ├── items.jsp
│       ├── billing.jsp
│       ├── help.jsp
│       └── logout
└── pom.xml
```

## Installation & Setup

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- Apache Tomcat 9+

### Steps to Run

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd billing-system
   ```

2. **Build the project**
   ```bash
   mvn clean package
   ```

3. **Deploy to Tomcat**
   - Copy the generated WAR file from `target/` to Tomcat's `webapps/` directory
   - Start Tomcat server

4. **Access the application**
   - Open browser and navigate to `http://localhost:8080/billing-system/`
   - Use default credentials:
     - **Admin:** username: `admin`, password: `admin123`
     - **User:** username: `user`, password: `user123`

## Usage Guide

### 1. Login
- Access the system using provided credentials
- Session timeout: 30 minutes

### 2. Add Customers
- Navigate to Customers section
- Click "Add New Customer"
- Fill in account number, name, address, and telephone
- Account numbers must be unique

### 3. Manage Items
- Go to Items section
- Add new items with ID, name, description, price, quantity, and category
- Use search to find specific items

### 4. Generate Bills
- Access Billing section
- Enter customer account number and units consumed
- System calculates amount at Rs. 15 per unit
- Bills are automatically saved

## Data Storage

The system uses text files for data persistence:
- `customers.txt` - Customer information
- `items.txt` - Item inventory
- `users.txt` - User accounts

## Security Features

- Session-based authentication
- Input validation
- SQL injection prevention
- Secure logout functionality

## Browser Compatibility

- Chrome 80+
- Firefox 75+
- Safari 13+
- Edge 80+

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is developed for educational purposes.

## Support

For technical support or questions, please refer to the Help section within the application or contact the development team.

## Future Enhancements

- Database integration (MySQL/PostgreSQL)
- Advanced reporting and analytics
- Email notifications
- Mobile responsive design
- API endpoints for external integrations
- Backup and restore functionality
