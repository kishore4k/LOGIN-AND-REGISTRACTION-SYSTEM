# Java Login and Registration System

A complete console-based login and registration system using Java and MySQL with proper MVC architecture.

## Prerequisites

### 1. Install Java Development Kit (JDK)
- Download JDK 8 or higher from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
- Install and set JAVA_HOME environment variable
- Verify installation: `java -version` and `javac -version`

### 2. Install MySQL
- Download MySQL Community Server from [MySQL Downloads](https://dev.mysql.com/downloads/mysql/)
- Install MySQL with default settings
- Remember your root password (default is often 'root')
- Verify installation: `mysql --version`

### 3. Download MySQL JDBC Driver
- Download MySQL Connector/J from [MySQL Connector/J Downloads](https://dev.mysql.com/downloads/connector/j/)
- Add the JAR file to your classpath or place it in the project directory

## Setup Instructions

### 1. Database Setup
1. Start MySQL service
2. Open MySQL command line or MySQL Workbench
3. Run the setup.sql file:
   ```sql
   source setup.sql
   ```
   Or copy and paste the contents of setup.sql into your MySQL client

### 2. Configure Database Connection
- Open `dao/DBConnection.java`
- Update the database credentials if needed:
  - URL: `jdbc:mysql://localhost:3306/login_system`
  - Username: `root` (or your MySQL username)
  - Password: `root` (or your MySQL password)

### 3. Compile and Run

#### Option 1: Using the batch file (Windows)
```bash
compile_and_run.bat
```

#### Option 2: Manual compilation
```bash
# Compile all Java files
javac model/*.java dao/*.java service/*.java main/*.java

# Run the application
java main.LoginApp
```

## Project Structure

```
LoginRegistrationSystem/
│
├── model/
│   └── User.java              # User model class
│
├── dao/
│   ├── DBConnection.java      # Database connection utility
│   └── UserDAO.java           # Data Access Object for user operations
│
├── service/
│   └── UserService.java       # Business logic layer
│
├── main/
│   └── LoginApp.java          # Main application entry point
│
├── setup.sql                  # Database setup script
├── compile_and_run.bat        # Windows batch file to compile and run
└── README.md                  # This file
```

## Features

- **User Registration**: Create new user accounts with validation
- **User Login**: Authenticate existing users
- **Input Validation**: 
  - Username cannot be empty
  - Password must be at least 6 characters
- **Database Integration**: MySQL database with proper JDBC connection
- **MVC Architecture**: Clean separation of concerns
- **Error Handling**: Proper error messages and exception handling

## Usage

1. Run the application
2. Choose from the menu:
   - **1. Register**: Create a new user account
   - **2. Login**: Login with existing credentials
   - **3. Exit**: Close the application

### Sample Interaction
```
Welcome to Login and Registration System
========================================
Please choose an option:
1. Register
2. Login
3. Exit
Enter your choice (1-3): 1

--- User Registration ---
Enter username: john_doe
Enter password: mypassword123
Registration Successful

Please choose an option:
1. Register
2. Login
3. Exit
Enter your choice (1-3): 2

--- User Login ---
Enter username: john_doe
Enter password: mypassword123
Login Successful
```

## Troubleshooting

### Common Issues

1. **ClassNotFoundException: com.mysql.cj.jdbc.Driver**
   - Ensure MySQL JDBC driver is in your classpath
   - Download mysql-connector-java JAR file

2. **SQLException: Access denied**
   - Check your MySQL username and password in DBConnection.java
   - Ensure MySQL service is running

3. **SQLException: Unknown database 'login_system'**
   - Run the setup.sql script to create the database and table

4. **Connection timeout**
   - Verify MySQL is running on localhost:3306
   - Check firewall settings

## Security Notes

- This is a basic implementation for learning purposes
- In production, passwords should be hashed (use BCrypt or similar)
- Use connection pooling for better performance
- Implement proper input sanitization to prevent SQL injection
- Add logging for better debugging and monitoring