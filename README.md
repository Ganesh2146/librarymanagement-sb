# Library Management System - ORM Project

A comprehensive library management system built with **Hibernate ORM** framework to manage interactions with a relational database.

## 📋 Project Overview

This project implements a complete library management system with the following features:

### Database Schema

The system uses three main tables:

1. **books**
   - `id` (Primary Key)
   - `title`
   - `author`
   - `genre`

2. **members**
   - `id` (Primary Key)
   - `name`
   - `membership_type`
   - `contact_number`

3. **loans**
   - `id` (Primary Key)
   - `book_id` (Foreign Key → books)
   - `member_id` (Foreign Key → members)
   - `loan_date`
   - `return_date`

### Required Functionalities (Implemented)

✅ **1. Retrieve Books on Loan**
   - Displays all books currently on loan
   - Shows member name and loan date
   - Filtered to show only active loans (return_date is NULL)

✅ **2. Add New Loan Record**
   - Creates a loan record linking book and member
   - Validates book and member existence
   - Prevents duplicate loans for the same book
   - Automatically sets loan date

✅ **3. Remove Book from Database**
   - Deletes a book from the system
   - Validates book existence
   - Prevents deletion if book is currently on loan
   - Cascading delete handled by Hibernate

## 🏗️ Project Structure

```
libsystem/
├── src/main/java/com/library/
│   ├── model/               # Entity classes
│   │   ├── Book.java
│   │   ├── Member.java
│   │   └── Loan.java
│   ├── dao/                 # Data Access Objects
│   │   ├── BookDAO.java
│   │   ├── MemberDAO.java
│   │   └── LoanDAO.java
│   ├── service/             # Business logic layer
│   │   └── LibraryService.java
│   ├── util/                # Utility classes
│   │   └── HibernateUtil.java
│   └── LibraryManagementApp.java  # Main demo application
├── src/main/resources/
│   └── hibernate.cfg.xml    # Hibernate configuration
└── pom.xml                  # Maven dependencies
```

## 🔧 Technologies Used

- **Java 11**
- **Hibernate ORM 5.6.15**
- **MySQL 8.0** (Database)
- **Maven** (Build tool)
- **JPA Annotations** (For entity mapping)

## 📦 Setup Instructions

### Prerequisites

1. **Java Development Kit (JDK) 11 or higher**
2. **MySQL Server 8.0+**
3. **Maven 3.6+**
4. **IDE** (Eclipse, IntelliJ IDEA, or VS Code)

### Database Setup

1. Install and start MySQL server

2. The application will automatically create the database `library_db` on first run

3. **Optional**: If you want to manually create the database:
   ```sql
   CREATE DATABASE library_db;
   ```

4. Update database credentials in `hibernate.cfg.xml` if needed:
   ```xml
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">root</property>
   ```

### Build and Run

1. **Clone or navigate to the project directory:**
   ```bash
   cd libsystem
   ```

2. **Build the project using Maven:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.library.LibraryManagementApp"
   ```

   Or from your IDE:
   - Right-click on `LibraryManagementApp.java`
   - Select "Run As" → "Java Application"

## 🎯 Demo Application

The `LibraryManagementApp` class demonstrates all required functionalities:

1. **Adds sample books and members**
2. **Creates loan records** (Requirement 2)
3. **Displays books on loan** with member details (Requirement 1)
4. **Returns a book**
5. **Deletes a book** from the database (Requirement 3)

### Expected Output

When you run the application, you'll see:
- Books and members being added
- Loan records being created
- A formatted table showing all books currently on loan
- Book return confirmation
- Book deletion (with validation)

## 🔍 Key Features

### ORM Implementation
- Uses **Hibernate** as the ORM framework
- **JPA annotations** for entity mapping
- **Bidirectional relationships** between entities
- **Lazy/Eager loading** strategies
- **Cascade operations** for related entities

### Design Patterns
- **DAO Pattern** for data access abstraction
- **Service Layer** for business logic
- **Singleton Pattern** for SessionFactory
- **Repository Pattern** for database operations

### Data Validation
- Checks for null values
- Validates entity existence before operations
- Prevents invalid operations (e.g., deleting a book on loan)
- Transaction management with rollback support

## 📝 Configuration

### Hibernate Configuration (`hibernate.cfg.xml`)

The configuration file includes:
- Database connection settings
- SQL dialect for MySQL 8
- Auto-DDL (table creation/update)
- SQL logging (for debugging)
- Entity mappings

To change from development to production mode:
```xml
<!-- Change from "update" to "validate" -->
<property name="hibernate.hbm2ddl.auto">validate</property>
```

## 🧪 Testing

You can test the functionalities by:

1. **Running the demo application** to see all features in action

2. **Checking the database** to verify data persistence:
   ```sql
   USE library_db;
   SELECT * FROM books;
   SELECT * FROM members;
   SELECT * FROM loans;
   ```

3. **Creating custom test cases** using the service layer:
   ```java
   LibraryService service = new LibraryService();
   service.addBook("Test Book", "Test Author", "Fiction");
   service.displayAllBooks();
   ```

## 🚀 Extending the Project

Potential enhancements:
- Add a web interface using Servlets/JSP
- Implement search functionality by author/genre
- Add due date tracking and late fees
- Implement book reservation system
- Add user authentication and authorization
- Create REST API endpoints
- Add pagination for large datasets
- Implement advanced reporting features

## 📖 Usage Examples

### Adding a New Loan
```java
LibraryService service = new LibraryService();
service.addNewLoan(bookId, memberId);
```

### Viewing Books on Loan
```java
service.displayBooksOnLoan();
```

### Removing a Book
```java
service.removeBook(bookId);
```

## 🐛 Troubleshooting

### Common Issues

1. **Connection Error**
   - Ensure MySQL is running
   - Check credentials in `hibernate.cfg.xml`
   - Verify port 3306 is not blocked

2. **ClassNotFoundException**
   - Run `mvn clean install`
   - Refresh Maven dependencies

3. **Table Creation Failure**
   - Check MySQL user permissions
   - Ensure the user can CREATE/ALTER tables

## 📄 License

This project is created for educational purposes.

## 👥 Author

Library Management System - Hibernate ORM Implementation

---

**Note**: Make sure to update the MySQL connection details in `hibernate.cfg.xml` before running the application.
