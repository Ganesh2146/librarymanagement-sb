package com.library.controller;

import com.library.dao.AnalyticsDAO;
import com.library.dto.AnalyticsReportResponse;
import com.library.dto.AnalyticsReportResponse.*;
import com.library.model.Loan;
import com.library.model.analytics.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * REST Controller for Library Analytics
 * Exposes a single endpoint to retrieve comprehensive analytics report
 */
@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {
    
    private final AnalyticsDAO analyticsDAO;
    
    public AnalyticsController() {
        this.analyticsDAO = new AnalyticsDAO();
    }
    
    /**
     * GET /api/analytics/report
     * Returns comprehensive analytics report with all metrics
     * 
     * @return AnalyticsReportResponse containing all analytics data
     */
    @GetMapping("/report")
    public ResponseEntity<AnalyticsReportResponse> getAnalyticsReport() {
        try {
            System.out.println("\n📊 Analytics Report Request Received...");
            
            AnalyticsReportResponse response = new AnalyticsReportResponse();
            
            // 1. Loan Statistics
            System.out.println("  ➤ Gathering loan statistics...");
            LoanStatistics loanStats = analyticsDAO.getLoanStatistics();
            response.setLoanStatistics(new LoanStatisticsDTO(loanStats));
            
            // 2. Book Availability
            System.out.println("  ➤ Calculating book availability...");
            Map<String, Long> availability = analyticsDAO.getBookAvailabilityStatistics();
            response.setBookAvailability(new BookAvailabilityDTO(availability));
            
            // 3. Top Borrowed Books (Top 10)
            System.out.println("  ➤ Identifying top borrowed books...");
            List<BookAnalytics> topBooks = analyticsDAO.getMostBorrowedBooks(10);
            response.setTopBorrowedBooks(
                topBooks.stream()
                    .map(BookAnalyticsDTO::new)
                    .collect(Collectors.toList())
            );
            
            // 4. Genre Analytics
            System.out.println("  ➤ Analyzing genre distribution...");
            List<GenreAnalytics> genreStats = analyticsDAO.getBooksByGenre();
            response.setGenreAnalytics(
                genreStats.stream()
                    .map(GenreAnalyticsDTO::new)
                    .collect(Collectors.toList())
            );
            
            // 5. Top Active Members (Top 10)
            System.out.println("  ➤ Finding most active members...");
            List<MemberAnalytics> topMembers = analyticsDAO.getMostActiveMembers(10);
            response.setTopActiveMembers(
                topMembers.stream()
                    .map(MemberAnalyticsDTO::new)
                    .collect(Collectors.toList())
            );
            
            // 6. Membership Distribution
            System.out.println("  ➤ Computing membership distribution...");
            Map<String, Long> membershipStats = analyticsDAO.getMembersByMembershipType();
            Long totalMembers = membershipStats.values().stream().mapToLong(Long::longValue).sum();
            
            Map<String, MembershipTypeInfo> membershipDistribution = new HashMap<>();
            for (Map.Entry<String, Long> entry : membershipStats.entrySet()) {
                String type = entry.getKey() != null ? entry.getKey() : "Unspecified";
                Long count = entry.getValue();
                Double percentage = totalMembers > 0 ? (count * 100.0) / totalMembers : 0.0;
                membershipDistribution.put(type, new MembershipTypeInfo(count, percentage));
            }
            response.setMembershipDistribution(membershipDistribution);
            
            // 7. Overdue Loans
            System.out.println("  ➤ Checking for overdue loans...");
            List<Loan> overdueLoans = analyticsDAO.getOverdueLoans(14);
            List<OverdueLoanDTO> overdueDTOs = overdueLoans.stream()
                .map(loan -> {
                    OverdueLoanDTO dto = new OverdueLoanDTO();
                    dto.setLoanId(loan.getId());
                    dto.setBookTitle(loan.getBook().getTitle());
                    dto.setMemberName(loan.getMember().getName());
                    dto.setLoanDate(loan.getLoanDate().toString());
                    long daysOverdue = ChronoUnit.DAYS.between(loan.getLoanDate(), LocalDate.now()) - 14;
                    dto.setDaysOverdue(daysOverdue);
                    return dto;
                })
                .collect(Collectors.toList());
            response.setOverdueLoans(overdueDTOs);
            
            // 8. Never Borrowed Books
            System.out.println("  ➤ Finding never borrowed books...");
            List<BookAnalytics> neverBorrowed = analyticsDAO.getNeverBorrowedBooks();
            response.setNeverBorrowedBooks(
                neverBorrowed.stream()
                    .map(BookAnalyticsDTO::new)
                    .collect(Collectors.toList())
            );
            
            System.out.println("✅ Analytics Report Generated Successfully!\n");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.err.println("❌ Error generating analytics report: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * GET /api/analytics/summary
     * Returns a quick summary of key metrics
     * 
     * @return Map containing summary statistics
     */
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getQuickSummary() {
        try {
            System.out.println("\n📊 Quick Summary Request Received...");
            
            Map<String, Object> summary = new HashMap<>();
            
            // Loan statistics
            LoanStatistics loanStats = analyticsDAO.getLoanStatistics();
            summary.put("total_loans", loanStats.getTotalLoans());
            summary.put("active_loans", loanStats.getActiveLoans());
            summary.put("overdue_loans", loanStats.getOverdueLoans());
            summary.put("return_rate", String.format("%.1f%%", loanStats.getReturnRate()));
            
            // Book availability
            Map<String, Long> availability = analyticsDAO.getBookAvailabilityStatistics();
            summary.put("total_books", availability.get("totalBooks"));
            summary.put("books_available", availability.get("booksAvailable"));
            summary.put("books_on_loan", availability.get("booksOnLoan"));
            
            System.out.println("✅ Quick Summary Generated!\n");
            
            return ResponseEntity.ok(summary);
            
        } catch (Exception e) {
            System.err.println("❌ Error generating summary: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * GET /api/analytics/health
     * Health check endpoint
     * 
     * @return Health status
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "Library Analytics API");
        health.put("timestamp", java.time.LocalDateTime.now().toString());
        return ResponseEntity.ok(health);
    }
}
