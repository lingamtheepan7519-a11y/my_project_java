# MySQL Setup Guide for Pahana Edu Billing System

## Prerequisites

1. **MySQL Server 8.0+** installed and running
2. **Java 11+** (already configured)
3. **Maven** (already configured)

## Step 1: Install MySQL Server

### Windows:
1. Download MySQL Installer from: https://dev.mysql.com/downloads/installer/
2. Run the installer and choose "Developer Default" or "Server only"
3. Set root password during installation
4. Start MySQL service

### Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install mysql-server
sudo mysql_secure_installation
```

### macOS:
```bash
brew install mysql
brew services start mysql
```

## Step 2: Create Database and User

1. **Connect to MySQL:**
```bash
mysql -u root -p
```

2. **Create Database:**
```sql
CREATE DATABASE pahanaedu_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

3. **Create Application User (Optional but recommended):**
```sql
CREATE USER 'pahanaedu_user'@'localhost' IDENTIFIED BY 'your_secure_password';
GRANT ALL PRIVILEGES ON pahanaedu_db.* TO 'pahanaedu_user'@'localhost';
FLUSH PRIVILEGES;
```

## Step 3: Run Database Schema

1. **Execute the schema script:**
```bash
mysql -u root -p pahanaedu_db < database_schema.sql
```

Or copy-paste the contents of `database_schema.sql` into your MySQL client.

## Step 4: Configure Application

1. **Edit `src/main/resources/database.properties`:**
```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/pahanaedu_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.username=root
db.password=your_actual_password_here
db.pool.size=10
db.pool.maxLifetime=300000
db.pool.connectionTimeout=20000
db.pool.idleTimeout=300000
```

**Important:** Replace `your_actual_password_here` with your actual MySQL root password.

## Step 5: Build and Test

1. **Clean and build the project:**
```bash
mvn clean package
```

2. **Start the application:**
```bash
mvn tomcat7:run
```

3. **Test database connection:**
   - Open browser and go to: `http://localhost:8080/billing/test-db`
   - You should see a success message if everything is configured correctly

## Step 6: Verify Database Tables

Connect to MySQL and verify tables were created:

```sql
USE pahanaedu_db;
SHOW TABLES;
DESCRIBE users;
SELECT * FROM users;
```

## Troubleshooting

### Common Issues:

1. **Connection Refused:**
   - MySQL service not running
   - Wrong port (default: 3306)
   - Firewall blocking connection

2. **Access Denied:**
   - Wrong username/password
   - User doesn't have privileges
   - Host restrictions

3. **Driver Not Found:**
   - MySQL connector dependency missing
   - Classpath issues

4. **SSL/TLS Issues:**
   - Add `useSSL=false` to connection URL
   - Check MySQL SSL configuration

### Connection String Parameters:

```properties
# Basic connection
jdbc:mysql://localhost:3306/pahanaedu_db

# With options
jdbc:mysql://localhost:3306/pahanaedu_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8

# Remote connection (replace localhost with actual IP)
jdbc:mysql://192.168.1.100:3306/pahanaedu_db
```

## Performance Optimization

1. **Connection Pooling:** Already configured with HikariCP
2. **Indexes:** Already created in schema
3. **Query Optimization:** Use prepared statements
4. **Monitoring:** Enable MySQL slow query log

## Security Considerations

1. **Use dedicated database user** instead of root
2. **Limit user privileges** to only necessary operations
3. **Enable SSL/TLS** for production environments
4. **Regular password updates**
5. **Network access restrictions**

## Migration from Text Files

Once MySQL is working, you can migrate existing data:

1. **Export data** from text files
2. **Import into MySQL** using LOAD DATA or INSERT statements
3. **Update services** to use database instead of file operations
4. **Test thoroughly** before removing file-based code

## Next Steps

After successful MySQL setup:

1. **Update service classes** to use database operations
2. **Implement data persistence** methods
3. **Add transaction management**
4. **Implement backup strategies**
5. **Add database monitoring**

## Support

If you encounter issues:

1. Check MySQL error logs
2. Verify connection parameters
3. Test connection manually
4. Check firewall/network settings
5. Review MySQL user privileges
