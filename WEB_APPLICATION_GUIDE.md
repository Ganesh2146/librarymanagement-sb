# Library Management System - Web Application Guide

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- MySQL 8.0+
- Database named `library_db` (will be created automatically)

### Steps to Run

1. **Ensure MySQL is running** with the following credentials (or update in `application.properties`):
   - Host: localhost:3306
   - Username: root
   - Password: root

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the Spring Boot application**:
   ```bash
   mvn spring-boot:run
   ```
   
   Or run the main class directly:
   ```bash
   java -jar target/libsystem.jar
   ```
   
   Or from your IDE: Run `LibraryManagementWebApp.java`

4. **The application will start on http://localhost:8080**

## 📡 API Endpoints

### 1. Full Analytics Report
**Endpoint**: `GET /api/analytics/report`

**URL**: http://localhost:8080/api/analytics/report

**Description**: Returns comprehensive analytics report with all metrics

**Response**: JSON containing:
- Report metadata (timestamp, version)
- Loan statistics (total, active, returned, return rate, avg duration, overdue)
- Book availability (total, on loan, available, availability rate)
- Top 10 borrowed books
- Genre analytics
- Top 10 active members
- Membership type distribution
- Overdue loans list
- Never borrowed books

**Example using curl**:
```bash
curl http://localhost:8080/api/analytics/report
```

**Example using PowerShell**:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/analytics/report" -Method Get | ConvertTo-Json -Depth 10
```

### 2. Quick Summary
**Endpoint**: `GET /api/analytics/summary`

**URL**: http://localhost:8080/api/analytics/summary

**Description**: Returns quick summary of key metrics

**Response**: JSON with key statistics

**Example**:
```bash
curl http://localhost:8080/api/analytics/summary
```

### 3. Health Check
**Endpoint**: `GET /api/analytics/health`

**URL**: http://localhost:8080/api/analytics/health

**Description**: Check if the service is running

**Example**:
```bash
curl http://localhost:8080/api/analytics/health
```

## 🎨 Web Dashboard

Access the interactive web dashboard at:

**http://localhost:8080/analytics-dashboard.html**

This provides:
- Visual display of all analytics
- Interactive buttons to load reports
- Real-time data from database
- Beautiful UI with charts and tables

## 🧪 Testing with Sample Data

### Option 1: Use AnalyticsDemo
1. Uncomment the `populateSampleData()` line in `AnalyticsDemo.java`
2. Run the AnalyticsDemo class
3. This will populate the database with sample books, members, and loans

### Option 2: Use the existing CLI application
1. Run `LibraryManagementApp.java`
2. Use the menu to add books, members, and create loans
3. Then access the web endpoints

### Option 3: Insert data directly via SQL
```sql
USE library_db;

-- Insert sample books
INSERT INTO books (title, author, genre) VALUES 
('The Great Gatsby', 'F. Scott Fitzgerald', 'Classic Fiction'),
('1984', 'George Orwell', 'Dystopian'),
('To Kill a Mockingbird', 'Harper Lee', 'Classic Fiction');

-- Insert sample members
INSERT INTO members (name, membership_type, contact_number) VALUES 
('John Doe', 'Premium', '555-0101'),
('Jane Smith', 'Standard', '555-0102');

-- Insert sample loans
INSERT INTO loans (book_id, member_id, loan_date, return_date) VALUES 
(1, 1, '2026-02-10', NULL),
(2, 2, '2026-02-15', '2026-02-20');
```

## 📊 Sample Output

### Full Analytics Report (JSON)
```json
{
  "report_metadata": {
    "generated_at": "2026-02-25T10:30:00",
    "report_title": "Library Analytics Report",
    "version": "1.0"
  },
  "loan_statistics": {
    "total_loans": 12,
    "active_loans": 4,
    "returned_loans": 8,
    "return_rate": 66.67,
    "average_loan_duration": 7.5,
    "overdue_count": 2
  },
  "book_availability": {
    "total_books": 10,
    "books_on_loan": 4,
    "books_available": 6,
    "availability_rate": 60.0
  },
  "top_borrowed_books": [
    {
      "book_id": 1,
      "title": "The Great Gatsby",
      "author": "F. Scott Fitzgerald",
      "genre": "Classic Fiction",
      "total_loans": 3
    }
  ],
  "genre_analytics": [
    {
      "genre": "Classic Fiction",
      "total_books": 3,
      "total_loans": 8,
      "average_loans_per_book": 2.67
    }
  ],
  "top_active_members": [
    {
      "member_id": 1,
      "name": "John Smith",
      "membership_type": "Premium",
      "total_loans": 5,
      "active_loans": 2,
      "returned_loans": 3
    }
  ],
  "membership_distribution": {
    "Premium": {
      "count": 3,
      "percentage": 60.0
    },
    "Standard": {
      "count": 2,
      "percentage": 40.0
    }
  },
  "overdue_loans": [
    {
      "loan_id": 3,
      "book_title": "Harry Potter",
      "member_name": "John Smith",
      "loan_date": "2026-02-05",
      "days_overdue": 6
    }
  ],
  "never_borrowed_books": [
    {
      "book_id": 9,
      "title": "Moby Dick",
      "author": "Herman Melville",
      "genre": "Adventure",
      "total_loans": 0
    }
  ]
}
```

## 🛠️ Configuration

### Database Configuration
Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=root
spring.datasource.password=root
```

### Server Port
Change the port in `application.properties`:
```properties
server.port=8080
```

## 🔧 Troubleshooting

### Issue: Connection refused
**Solution**: Ensure MySQL is running and credentials are correct

### Issue: Port already in use
**Solution**: Change the port in application.properties or stop the service using port 8080

### Issue: No data returned
**Solution**: Ensure you have data in the database. Run AnalyticsDemo with sample data.

### Issue: CORS errors in browser
**Solution**: CORS is already configured in the application. Ensure you're accessing from the same domain or the configuration matches your needs.

## 📈 Architecture

```
┌─────────────────┐
│   Web Browser   │
│  (Dashboard)    │
└────────┬────────┘
         │ HTTP GET
         ▼
┌─────────────────────────────────┐
│   Spring Boot Application       │
│                                 │
│  ┌──────────────────────────┐  │
│  │  AnalyticsController     │  │
│  │  /api/analytics/report   │  │
│  └──────────┬───────────────┘  │
│             │                   │
│  ┌──────────▼───────────────┐  │
│  │  AnalyticsDAO            │  │
│  │  (Hibernate Queries)     │  │
│  └──────────┬───────────────┘  │
│             │                   │
└─────────────┼───────────────────┘
              │
     ┌────────▼────────┐
     │  MySQL Database │
     │   library_db    │
     └─────────────────┘
```

## 🎯 Key Features

✅ **Single Endpoint Architecture** - All analytics through one REST API call
✅ **Real-time Data** - Queries live database for current statistics
✅ **Comprehensive Metrics** - 8 different analytics categories
✅ **JSON Response** - Standard REST API format
✅ **Web Dashboard** - Beautiful HTML interface
✅ **CORS Enabled** - Can be accessed from any frontend
✅ **Spring Boot** - Modern Java framework
✅ **Hibernate Integration** - Existing ORM maintained

## 📝 Next Steps

1. **Access the endpoint**: http://localhost:8080/api/analytics/report
2. **View the dashboard**: http://localhost:8080/analytics-dashboard.html
3. **Integrate with your frontend**: Use the JSON API in your React/Angular/Vue application
4. **Deploy**: Package as JAR and deploy to any server

## 🔐 Security Notes

For production deployment:
- Add Spring Security for authentication
- Implement rate limiting
- Use environment variables for database credentials
- Enable HTTPS
- Add API versioning
