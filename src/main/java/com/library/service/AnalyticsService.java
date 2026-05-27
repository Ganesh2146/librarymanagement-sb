package com.library.service;

import com.library.dao.AnalyticsDAO;
import com.library.model.Loan;
import com.library.model.analytics.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

/**
 * Service class for generating and displaying entity analytics reports
 */
public class AnalyticsService {
    
    private AnalyticsDAO analyticsDAO;
    
    public AnalyticsService() {
        this.analyticsDAO = new AnalyticsDAO();
    }
    
    /**
     * Display a comprehensive analytics dashboard
     */
    public void displayAnalyticsDashboard() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║           LIBRARY MANAGEMENT SYSTEM - ANALYTICS DASHBOARD             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════╝\n");
        
        displayLoanStatistics();
        displayBookAvailability();
        displayTopBorrowedBooks(5);
        displayGenreAnalytics();
        displayTopActiveMembers(5);
        displayMembershipTypeDistribution();
        displayOverdueLoans();
        displayNeverBorrowedBooks();
        
        System.out.println("╔════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        END OF ANALYTICS REPORT                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════╝\n");
    }
    
    /**
     * Display overall loan statistics
     */
    public void displayLoanStatistics() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                       LOAN STATISTICS OVERVIEW                         │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        LoanStatistics stats = analyticsDAO.getLoanStatistics();
        
        System.out.println("  Total Loans:              " + stats.getTotalLoans());
        System.out.println("  Active Loans:             " + stats.getActiveLoans());
        System.out.println("  Returned Loans:           " + stats.getReturnedLoans());
        System.out.println("  Return Rate:              " + String.format("%.2f%%", stats.getReturnRate()));
        
        if (stats.getAverageLoanDuration() != null) {
            System.out.println("  Avg Loan Duration:        " + 
                String.format("%.1f days", stats.getAverageLoanDuration()));
        }
        
        System.out.println("  Overdue Loans:            " + stats.getOverdueLoans());
        System.out.println();
    }
    
    /**
     * Display book availability statistics
     */
    public void displayBookAvailability() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                     BOOK AVAILABILITY STATISTICS                       │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        Map<String, Long> availability = analyticsDAO.getBookAvailabilityStatistics();
        
        Long totalBooks = availability.getOrDefault("totalBooks", 0L);
        Long booksOnLoan = availability.getOrDefault("booksOnLoan", 0L);
        Long booksAvailable = availability.getOrDefault("booksAvailable", 0L);
        
        System.out.println("  Total Books in Library:   " + totalBooks);
        System.out.println("  Books Currently On Loan:  " + booksOnLoan);
        System.out.println("  Books Available:          " + booksAvailable);
        
        if (totalBooks > 0) {
            double availabilityRate = (booksAvailable * 100.0) / totalBooks;
            System.out.println("  Availability Rate:        " + String.format("%.2f%%", availabilityRate));
        }
        System.out.println();
    }
    
    /**
     * Display top borrowed books
     * @param limit Number of top books to display
     */
    public void displayTopBorrowedBooks(int limit) {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                         TOP " + limit + " MOST BORROWED BOOKS                         │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        List<BookAnalytics> topBooks = analyticsDAO.getMostBorrowedBooks(limit);
        
        if (topBooks.isEmpty()) {
            System.out.println("  No book borrowing data available.");
        } else {
            System.out.printf("  %-4s %-30s %-25s %-15s %-10s%n", 
                "Rank", "Title", "Author", "Genre", "Loans");
            System.out.println("  " + "─".repeat(90));
            
            int rank = 1;
            for (BookAnalytics book : topBooks) {
                String title = truncate(book.getTitle(), 30);
                String author = truncate(book.getAuthor(), 25);
                String genre = truncate(book.getGenre() != null ? book.getGenre() : "N/A", 15);
                
                System.out.printf("  %-4d %-30s %-25s %-15s %-10d%n",
                    rank++, title, author, genre, book.getTotalLoans());
            }
        }
        System.out.println();
    }
    
    /**
     * Display genre analytics
     */
    public void displayGenreAnalytics() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                        GENRE ANALYTICS REPORT                          │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        List<GenreAnalytics> genreStats = analyticsDAO.getBooksByGenre();
        
        if (genreStats.isEmpty()) {
            System.out.println("  No genre data available.");
        } else {
            System.out.printf("  %-25s %-15s %-15s %-20s%n", 
                "Genre", "Total Books", "Total Loans", "Avg Loans/Book");
            System.out.println("  " + "─".repeat(80));
            
            for (GenreAnalytics genre : genreStats) {
                String genreName = truncate(genre.getGenre() != null ? genre.getGenre() : "Unspecified", 25);
                System.out.printf("  %-25s %-15d %-15d %-20.2f%n",
                    genreName, 
                    genre.getTotalBooks(), 
                    genre.getTotalLoans(),
                    genre.getAverageLoansPerBook());
            }
        }
        System.out.println();
    }
    
    /**
     * Display top active members
     * @param limit Number of top members to display
     */
    public void displayTopActiveMembers(int limit) {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                      TOP " + limit + " MOST ACTIVE MEMBERS                         │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        List<MemberAnalytics> topMembers = analyticsDAO.getMostActiveMembers(limit);
        
        if (topMembers.isEmpty()) {
            System.out.println("  No member activity data available.");
        } else {
            System.out.printf("  %-4s %-25s %-20s %-12s %-12s %-12s%n", 
                "Rank", "Name", "Membership Type", "Total", "Active", "Returned");
            System.out.println("  " + "─".repeat(90));
            
            int rank = 1;
            for (MemberAnalytics member : topMembers) {
                String name = truncate(member.getName(), 25);
                String membershipType = truncate(
                    member.getMembershipType() != null ? member.getMembershipType() : "N/A", 20);
                
                System.out.printf("  %-4d %-25s %-20s %-12d %-12d %-12d%n",
                    rank++, name, membershipType,
                    member.getTotalLoans(),
                    member.getActiveLoans(),
                    member.getReturnedLoans());
            }
        }
        System.out.println();
    }
    
    /**
     * Display membership type distribution
     */
    public void displayMembershipTypeDistribution() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                  MEMBERSHIP TYPE DISTRIBUTION                          │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        Map<String, Long> membershipStats = analyticsDAO.getMembersByMembershipType();
        
        if (membershipStats.isEmpty()) {
            System.out.println("  No membership data available.");
        } else {
            Long totalMembers = membershipStats.values().stream().mapToLong(Long::longValue).sum();
            
            System.out.printf("  %-30s %-15s %-15s%n", "Membership Type", "Count", "Percentage");
            System.out.println("  " + "─".repeat(65));
            
            for (Map.Entry<String, Long> entry : membershipStats.entrySet()) {
                String membershipType = truncate(
                    entry.getKey() != null ? entry.getKey() : "Unspecified", 30);
                Long count = entry.getValue();
                double percentage = totalMembers > 0 ? (count * 100.0) / totalMembers : 0.0;
                
                System.out.printf("  %-30s %-15d %-15s%n",
                    membershipType, count, String.format("%.2f%%", percentage));
            }
            
            System.out.println("  " + "─".repeat(65));
            System.out.printf("  %-30s %-15d%n", "TOTAL MEMBERS", totalMembers);
        }
        System.out.println();
    }
    
    /**
     * Display overdue loans (loans older than 14 days)
     */
    public void displayOverdueLoans() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                          OVERDUE LOANS REPORT                          │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        List<Loan> overdueLoans = analyticsDAO.getOverdueLoans(14);
        
        if (overdueLoans.isEmpty()) {
            System.out.println("  No overdue loans. All books are on track!");
        } else {
            System.out.printf("  %-30s %-25s %-15s %-15s%n", 
                "Book Title", "Member Name", "Loan Date", "Days Overdue");
            System.out.println("  " + "─".repeat(90));
            
            for (Loan loan : overdueLoans) {
                String bookTitle = truncate(loan.getBook().getTitle(), 30);
                String memberName = truncate(loan.getMember().getName(), 25);
                long daysOverdue = ChronoUnit.DAYS.between(loan.getLoanDate(), LocalDate.now()) - 14;
                
                System.out.printf("  %-30s %-25s %-15s %-15d%n",
                    bookTitle, 
                    memberName,
                    loan.getLoanDate(),
                    daysOverdue);
            }
            
            System.out.println("\n  Total Overdue Loans: " + overdueLoans.size());
        }
        System.out.println();
    }
    
    /**
     * Display books that have never been borrowed
     */
    public void displayNeverBorrowedBooks() {
        System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                       NEVER BORROWED BOOKS                             │");
        System.out.println("└────────────────────────────────────────────────────────────────────────┘");
        
        List<BookAnalytics> neverBorrowed = analyticsDAO.getNeverBorrowedBooks();
        
        if (neverBorrowed.isEmpty()) {
            System.out.println("  All books have been borrowed at least once!");
        } else {
            System.out.printf("  %-30s %-25s %-20s%n", "Title", "Author", "Genre");
            System.out.println("  " + "─".repeat(80));
            
            for (BookAnalytics book : neverBorrowed) {
                String title = truncate(book.getTitle(), 30);
                String author = truncate(book.getAuthor(), 25);
                String genre = truncate(book.getGenre() != null ? book.getGenre() : "N/A", 20);
                
                System.out.printf("  %-30s %-25s %-20s%n", title, author, genre);
            }
            
            System.out.println("\n  Total Never Borrowed Books: " + neverBorrowed.size());
        }
        System.out.println();
    }
    
    /**
     * Display a quick summary report
     */
    public void displayQuickSummary() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    QUICK ANALYTICS SUMMARY                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════╝\n");
        
        LoanStatistics stats = analyticsDAO.getLoanStatistics();
        Map<String, Long> availability = analyticsDAO.getBookAvailabilityStatistics();
        
        System.out.println("  📚 Total Books: " + availability.getOrDefault("totalBooks", 0L));
        System.out.println("  ✅ Available: " + availability.getOrDefault("booksAvailable", 0L));
        System.out.println("  📖 On Loan: " + availability.getOrDefault("booksOnLoan", 0L));
        System.out.println("  📊 Total Loans: " + stats.getTotalLoans());
        System.out.println("  ⏰ Overdue: " + stats.getOverdueLoans());
        System.out.println("  📈 Return Rate: " + String.format("%.1f%%", stats.getReturnRate()));
        System.out.println();
    }
    
    /**
     * Helper method to truncate strings to fit column width
     */
    private String truncate(String str, int maxLength) {
        if (str == null) return "";
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }
}
