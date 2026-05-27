# Entity Analytics Report - Documentation

## Overview
The Entity Analytics Report is an advanced feature extension for the Library Management System that provides comprehensive analysis and insights on stored records including books, members, and loans.

## Features

### 1. **Loan Statistics Overview**
- Total number of loans in the system
- Active loans (books currently checked out)
- Returned loans
- Return rate percentage
- Average loan duration in days
- Overdue loans count

### 2. **Book Availability Statistics**
- Total books in library
- Books currently on loan
- Books available for checkout
- Availability rate percentage

### 3. **Top Borrowed Books Analysis**
- Displays the most popular books by loan frequency
- Shows book title, author, genre, and total loan count
- Configurable limit (default: top 5)

### 4. **Genre Analytics**
- Books distribution by genre
- Total loans per genre
- Average loans per book for each genre
- Identifies most popular genres

### 5. **Member Activity Analytics**
- Most active members by loan frequency
- Total loans per member
- Active vs returned loans breakdown
- Member engagement metrics

### 6. **Membership Type Distribution**
- Member count by membership type (Premium/Standard)
- Percentage distribution
- Total member count

### 7. **Overdue Loans Report**
- List of books that haven't been returned within 14 days
- Shows book title, member name, loan date, and days overdue
- Helps in follow-up and collection management

### 8. **Never Borrowed Books**
- Identifies books that have never been borrowed
- Helps in inventory optimization
- Can inform purchasing decisions

## New Classes Added

### Analytics DTO Classes (in `com.library.model.analytics` package)

#### 1. `BookAnalytics.java`
Data Transfer Object for book analytics containing:
- Book ID, title, author, genre
- Total loans count
- Active loans count
- Popularity score

#### 2. `MemberAnalytics.java`
Data Transfer Object for member analytics containing:
- Member ID, name, membership type
- Total loans count
- Active loans count
- Returned loans count
- Activity score

#### 3. `GenreAnalytics.java`
Data Transfer Object for genre analytics containing:
- Genre name
- Total books in genre
- Total loans for genre
- Average loans per book

#### 4. `LoanStatistics.java`
Data Transfer Object for overall loan statistics containing:
- Total loans
- Active loans
- Returned loans
- Return rate percentage
- Average loan duration
- Overdue loans count

### DAO Layer

#### `AnalyticsDAO.java` (in `com.library.dao` package)
Performs complex analytical queries using Hibernate HQL:
- `getMostBorrowedBooks(limit)` - Get top borrowed books
- `getBooksByGenre()` - Get analytics grouped by genre
- `getMostActiveMembers(limit)` - Get most active members
- `getLoanStatistics()` - Get overall loan statistics
- `getMembersByMembershipType()` - Get member distribution
- `getBookAvailabilityStatistics()` - Get availability metrics
- `getNeverBorrowedBooks()` - Get books never borrowed
- `getOverdueLoans(daysOverdue)` - Get overdue loans

### Service Layer

#### `AnalyticsService.java` (in `com.library.service` package)
High-level service for generating formatted analytics reports:
- `displayAnalyticsDashboard()` - Comprehensive analytics dashboard
- `displayQuickSummary()` - Quick summary of key metrics
- `displayLoanStatistics()` - Detailed loan statistics
- `displayBookAvailability()` - Book availability report
- `displayTopBorrowedBooks(limit)` - Top borrowed books
- `displayGenreAnalytics()` - Genre analysis
- `displayTopActiveMembers(limit)` - Most active members
- `displayMembershipTypeDistribution()` - Membership distribution
- `displayOverdueLoans()` - Overdue loans report
- `displayNeverBorrowedBooks()` - Never borrowed books

## Integration with Main Application

The analytics functionality has been integrated into the main menu system:

### Menu Options Added:
- **Option 10**: View Analytics Dashboard - Displays comprehensive analytics report
- **Option 11**: View Quick Analytics Summary - Shows key metrics at a glance

## Usage Examples

### 1. From Main Application (Interactive Mode)
```
Run LibraryManagementApp.java
Select option 10 or 11 from the menu
```

### 2. Programmatic Usage
```java
// Create analytics service
AnalyticsService analyticsService = new AnalyticsService();

// Display full dashboard
analyticsService.displayAnalyticsDashboard();

// Or display specific reports
analyticsService.displayTopBorrowedBooks(10);
analyticsService.displayGenreAnalytics();
analyticsService.displayOverdueLoans();
```

### 3. Using the Demo Application
```java
// Run the demo class
Run AnalyticsDemo.java

// Optionally populate sample data first (uncomment in main method)
populateSampleData();
```

## Technical Details

### Technologies Used:
- **Hibernate ORM** - For data access and complex queries
- **HQL (Hibernate Query Language)** - For analytical queries
- **Java Stream API** - For data processing
- **Java Time API** - For date calculations

### Query Optimization:
- Uses JOIN operations for efficient data retrieval
- Implements aggregate functions (COUNT, SUM, AVG)
- Utilizes GROUP BY for categorized analytics
- Employs CASE statements for conditional aggregation

### Design Patterns:
- **DTO Pattern** - Separates data transfer from entities
- **DAO Pattern** - Encapsulates data access logic
- **Service Layer Pattern** - Business logic separation
- **Single Responsibility Principle** - Each class has one purpose

## Benefits

1. **Data-Driven Decisions**: Make informed decisions about book purchases and inventory
2. **Member Engagement**: Identify and reward active members
3. **Collection Management**: Track overdue items efficiently
4. **Performance Metrics**: Monitor library operations with KPIs
5. **Trend Analysis**: Understand reading preferences and patterns
6. **Resource Optimization**: Identify underutilized resources

## Future Enhancements

Potential improvements for the analytics system:
1. Time-series analysis (trends over months/years)
2. Export reports to PDF/Excel
3. Graphical visualizations (charts and graphs)
4. Predictive analytics (forecast demand)
5. Custom report builder
6. Email alerts for overdue books
7. Member behavior clustering
8. Seasonal trend analysis

## Sample Output

```
╔════════════════════════════════════════════════════════════════════════╗
║           LIBRARY MANAGEMENT SYSTEM - ANALYTICS DASHBOARD             ║
╚════════════════════════════════════════════════════════════════════════╝

┌────────────────────────────────────────────────────────────────────────┐
│                       LOAN STATISTICS OVERVIEW                         │
└────────────────────────────────────────────────────────────────────────┘
  Total Loans:              156
  Active Loans:             23
  Returned Loans:           133
  Return Rate:              85.26%
  Avg Loan Duration:        12.3 days
  Overdue Loans:            5

┌────────────────────────────────────────────────────────────────────────┐
│                         TOP 5 MOST BORROWED BOOKS                      │
└────────────────────────────────────────────────────────────────────────┘
  Rank Title                          Author                    Genre           Loans     
  ──────────────────────────────────────────────────────────────────────────────────────
  1    The Great Gatsby               F. Scott Fitzgerald       Classic         34       
  2    1984                           George Orwell             Dystopian       28       
  3    Harry Potter                   J.K. Rowling              Fantasy         25       
  4    To Kill a Mockingbird          Harper Lee                Classic         22       
  5    Pride and Prejudice            Jane Austen               Romance         19       
```

## Conclusion

The Entity Analytics Report extension significantly enhances the Library Management System by providing actionable insights, improving operational efficiency, and enabling data-driven decision making.
