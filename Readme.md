# Expense Tracker

A comprehensive personal finance management application built with Java that helps users track, categorize, and analyze their expenses with ease.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Setup Instructions](#setup-instructions)
- [Usage Guide](#usage-guide)
- [Database Schema](#database-schema)

---

## 🎯 Overview

Expense Tracker is a console-based application that empowers users to manage their personal finances efficiently. With an intuitive interface and robust backend, it allows users to add, update, delete, and analyze their expenses across different categories with date-based filtering and summarization capabilities.

---

## ✨ Features

### Core Functionality

- **Customer Management**
  - Register new customers with email verification
  - Delete user accounts with confirmation
  - Unique email constraint to prevent duplicate accounts

- **Expense Management**
  - Add expenses with custom descriptions and categories
  - Update existing expenses (amount, category, description)
  - Delete expenses with validation
  - View all expenses in a structured format

- **Category-Based Organization**
  - Predefined expense categories
  - Categorize expenses for better tracking
  - View summary by category

- **Advanced Analytics**
  - Summarize expenses by category
  - Monthly expense breakdown
  - Date-based expense filtering
  - Total expense calculations

- **Data Persistence**
  - MySQL database integration
  - Automatic schema creation on first run
  - Secure data storage and retrieval

---

## 🛠️ Tech Stack

| Component | Technology |
|-----------|------------|
| **Language** | Java 11+ |
| **Database** | MySQL 8.0+ |
| **JDBC Driver** | MySQL Connector/J |
| **IDE** | IntelliJ IDEA / Eclipse |
| **Build** | Maven/Gradle (IML) |

---

## 🏗️ Architecture

```mermaid
graph TB
    subgraph "Presentation Layer"
        App["App.java<br/>(Entry Point)"]
    end
    
    subgraph "Service Layer"
        AppService["AppService<br/>(App Control)"]
        CustomerService["CustomerService<br/>(Customer Ops)"]
        ExpenseService["ExpenseService<br/>(Expense Ops)"]
        CategoryService["CategoryService<br/>(Category Ops)"]
    end
    
    subgraph "Data Layer"
        CustomerUtil["CustomerUtil"]
        ExpenseUtil["ExpenseUtil"]
        CategoryUtil["CategoryUtil"]
        DatabaseConnection["DatabaseConnection"]
        DBConfig["DBConfig"]
    end
    
    subgraph "Domain Models"
        Customer["Customer"]
        Expense["Expense"]
        Category["Category"]
        CategoryExpense["CategoryExpense"]
        ExpenseSummary["ExpenseSummary"]
    end
    
    subgraph "Database"
        MySQL["MySQL Database"]
    end
    
    App -->|Input/Output| AppService
    AppService -->|Delegates| CustomerService
    AppService -->|Delegates| ExpenseService
    AppService -->|Delegates| CategoryService
    
    CustomerService -->|Uses| CustomerUtil
    ExpenseService -->|Uses| ExpenseUtil
    CategoryService -->|Uses| CategoryUtil
    
    CustomerUtil -->|CRUD| DatabaseConnection
    ExpenseUtil -->|CRUD| DatabaseConnection
    CategoryUtil -->|CRUD| DatabaseConnection
    
    DatabaseConnection -->|Config| DBConfig
    DatabaseConnection -->|Execute| MySQL
    
    CustomerUtil -->|Maps| Customer
    ExpenseUtil -->|Maps| Expense
    CategoryUtil -->|Maps| Category
    ExpenseUtil -->|Maps| CategoryExpense
    ExpenseUtil -->|Maps| ExpenseSummary
```

### Layer Responsibilities

**Presentation Layer (`App.java`)**
- Entry point for the application
- Handles user input/output
- Manages main application flow

**Service Layer**
- `AppService`: Application control and menu management
- `CustomerService`: Customer business logic
- `ExpenseService`: Expense operations and analytics
- `CategoryService`: Category management

**Data Layer (Util)**
- `DatabaseConnection`: Database connectivity and table creation
- `DBConfig`: Database configuration constants
- `CustomerUtil`, `ExpenseUtil`, `CategoryUtil`: CRUD operations

**Domain Models (POJO)**
- Plain Java objects representing database entities

---

## 📁 Project Structure

```
ExpenseTracker/
├── src/
│   ├── App.java                          # Application entry point
│   ├── Pojo/
│   │   ├── Category.java                 # Category entity
│   │   ├── CategoryExpense.java          # Expense with category details
│   │   ├── Customer.java                 # Customer entity
│   │   ├── Expense.java                  # Expense entity
│   │   ├── ExpenseMenu.java              # Menu helper
│   │   └── ExpenseSummary.java           # Summary statistics
│   ├── Service/
│   │   ├── AppService.java               # Application flow control
│   │   ├── CategoryService.java          # Category operations
│   │   ├── CustomerService.java          # Customer operations
│   │   └── ExpenseService.java           # Expense operations
│   └── Util/
│       ├── CategoryUtil.java             # Category database operations
│       ├── CustomerUtil.java             # Customer database operations
│       ├── DatabaseConnection.java       # DB connection & schema setup
│       ├── DBconfig.java                 # Database configuration
│       ├── ExpenseUtil.java              # Expense database operations
│       └── Helper.java                   # Utility functions
├── ExpenseTracker.iml                    # IntelliJ project configuration
└── Readme.md                             # Project documentation
```

---

## ⚙️ Setup Instructions

### Prerequisites

- Java JDK 11 or higher
- MySQL 8.0 or higher
- MySQL JDBC Driver (already configured in project)

### Steps

#### 1. **Clone/Download the Project**
```bash
cd ExpenseTracker
```

#### 2. **Configure Database Connection**

Edit `src/Util/DBconfig.java`:
```java
public static final String url = "jdbc:mysql://localhost:3306/";
public static final String user = "root";           // Your MySQL username
public static final String password = "ankit@123"; // Your MySQL password
public static final String db_name = "expense_tracker";
```

#### 3. **Ensure MySQL is Running**
```bash
# Linux/Mac
mysql -u root -p

# Windows (if MySQL is in PATH)
mysql -u root -p
```

#### 4. **Compile the Project**
```bash
javac -d bin src/**/*.java
```

#### 5. **Run the Application**
```bash
java -cp bin App
```

The application will automatically:
- Create the database if it doesn't exist
- Create required tables (Customer, Category, Expense)
- Initialize the application

---

## 📖 Usage Guide

### Main Menu Operations

```
1. Add new Customer
   - Register with name and email
   - Email must be unique
   
2. Add new Expense
   - Select category
   - Enter amount and description
   - Date defaults to current date
   
3. Show your expenses
   - View all expenses
   - View expenses within a date range
   
4. Summarize your expense
   - Summary by Category: Total spending per category
   - Summary by Month: Monthly spending breakdown
   
5. Update Expense
   - Modify amount, category, or description
   - Select expense by ID
   
6. Delete Expense
   - Remove expense permanently
   - Requires confirmation
   
7. Delete your account
   - Permanently delete customer profile
   - Cascades to all associated expenses
```

### Example Workflow

```
1. Start Application → Authenticate with email
2. Add Customer → Register new user
3. Add Expense → Track spending with categories
4. View Expenses → Review transactions
5. Summarize → Analyze spending patterns
6. Update/Delete → Maintain accuracy
```

---

## 🗄️ Database Schema

```mermaid
erDiagram
    CUSTOMER ||--o{ EXPENSE : has
    CATEGORY ||--o{ EXPENSE : categorizes
    
    CUSTOMER {
        int user_id PK "Auto-increment"
        string name "Not null"
        string email UK "Unique, Not null"
    }
    
    CATEGORY {
        int category_id PK "Auto-increment"
        string title "Unique, Not null"
    }
    
    EXPENSE {
        int expense_id PK "Auto-increment"
        int user_id FK "References Customer"
        int category_id FK "References Category"
        int amount "Not null"
        string description
        date date "Default: Current date"
    }
```

### Table Details

**Customer Table**
- `user_id`: Primary key, auto-increment
- `name`: Customer name (required)
- `email`: Unique identifier (required)

**Category Table**
- `category_id`: Primary key, auto-increment
- `title`: Category name (unique, required)

**Expense Table**
- `expense_id`: Primary key, auto-increment
- `user_id`: Foreign key to Customer
- `category_id`: Foreign key to Category
- `amount`: Expense amount
- `description`: Transaction details
- `date`: Transaction date (defaults to current date)

---

## 🎓 Key Design Patterns

- **Service Layer Pattern**: Separation of business logic from data access
- **DAO Pattern**: Data Access Objects for database operations
- **MVC Architecture**: Models (POJO), Views (Console UI), Controllers (Service)
- **Singleton Pattern**: Database connection management

---

## 🚀 Future Enhancements

- GUI using react and tailwind
- Budget management and alerts
- Recurring expenses
- Multi-user data isolation improvements
- Export to CSV/PDF
- User authentication with passwords

---

## 📝 Notes

- Database credentials are stored in `DBconfig.java` (update with your MySQL credentials)
- Auto-increment IDs ensure data integrity
- Foreign key constraints maintain referential integrity
- Date tracking provides temporal analytics capabilities

---

## 👤 Author

Ankit Kumar ([@ankitkumar910](https://github.com/ankitkumar910))

---

**Last Updated**: June 2026