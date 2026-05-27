package com.library.dto;

import com.library.model.analytics.*;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Comprehensive Analytics Report Response DTO for REST API
 * This class aggregates all analytics data into a single JSON response
 */
public class AnalyticsReportResponse {
    
    @JsonProperty("report_metadata")
    private ReportMetadata reportMetadata;
    
    @JsonProperty("loan_statistics")
    private LoanStatisticsDTO loanStatistics;
    
    @JsonProperty("book_availability")
    private BookAvailabilityDTO bookAvailability;
    
    @JsonProperty("top_borrowed_books")
    private List<BookAnalyticsDTO> topBorrowedBooks;
    
    @JsonProperty("genre_analytics")
    private List<GenreAnalyticsDTO> genreAnalytics;
    
    @JsonProperty("top_active_members")
    private List<MemberAnalyticsDTO> topActiveMembers;
    
    @JsonProperty("membership_distribution")
    private Map<String, MembershipTypeInfo> membershipDistribution;
    
    @JsonProperty("overdue_loans")
    private List<OverdueLoanDTO> overdueLoans;
    
    @JsonProperty("never_borrowed_books")
    private List<BookAnalyticsDTO> neverBorrowedBooks;
    
    // Constructors
    public AnalyticsReportResponse() {
        this.reportMetadata = new ReportMetadata();
    }
    
    // Inner class for report metadata
    public static class ReportMetadata {
        @JsonProperty("generated_at")
        private String generatedAt;
        
        @JsonProperty("report_title")
        private String reportTitle = "Library Analytics Report";
        
        @JsonProperty("version")
        private String version = "1.0";
        
        public ReportMetadata() {
            this.generatedAt = java.time.LocalDateTime.now().toString();
        }
        
        // Getters and Setters
        public String getGeneratedAt() { return generatedAt; }
        public void setGeneratedAt(String generatedAt) { this.generatedAt = generatedAt; }
        public String getReportTitle() { return reportTitle; }
        public void setReportTitle(String reportTitle) { this.reportTitle = reportTitle; }
        public String getVersion() { return version; }
        public void setVersion(String version) { this.version = version; }
    }
    
    // Inner class for loan statistics
    public static class LoanStatisticsDTO {
        @JsonProperty("total_loans")
        private Long totalLoans;
        
        @JsonProperty("active_loans")
        private Long activeLoans;
        
        @JsonProperty("returned_loans")
        private Long returnedLoans;
        
        @JsonProperty("return_rate")
        private Double returnRate;
        
        @JsonProperty("average_loan_duration")
        private Double averageLoanDuration;
        
        @JsonProperty("overdue_count")
        private Long overdueCount;
        
        public LoanStatisticsDTO() {}
        
        public LoanStatisticsDTO(LoanStatistics stats) {
            this.totalLoans = stats.getTotalLoans();
            this.activeLoans = stats.getActiveLoans();
            this.returnedLoans = stats.getReturnedLoans();
            this.returnRate = stats.getReturnRate();
            this.averageLoanDuration = stats.getAverageLoanDuration();
            this.overdueCount = stats.getOverdueLoans();
        }
        
        // Getters and Setters
        public Long getTotalLoans() { return totalLoans; }
        public void setTotalLoans(Long totalLoans) { this.totalLoans = totalLoans; }
        public Long getActiveLoans() { return activeLoans; }
        public void setActiveLoans(Long activeLoans) { this.activeLoans = activeLoans; }
        public Long getReturnedLoans() { return returnedLoans; }
        public void setReturnedLoans(Long returnedLoans) { this.returnedLoans = returnedLoans; }
        public Double getReturnRate() { return returnRate; }
        public void setReturnRate(Double returnRate) { this.returnRate = returnRate; }
        public Double getAverageLoanDuration() { return averageLoanDuration; }
        public void setAverageLoanDuration(Double averageLoanDuration) { this.averageLoanDuration = averageLoanDuration; }
        public Long getOverdueCount() { return overdueCount; }
        public void setOverdueCount(Long overdueCount) { this.overdueCount = overdueCount; }
    }
    
    // Inner class for book availability
    public static class BookAvailabilityDTO {
        @JsonProperty("total_books")
        private Long totalBooks;
        
        @JsonProperty("books_on_loan")
        private Long booksOnLoan;
        
        @JsonProperty("books_available")
        private Long booksAvailable;
        
        @JsonProperty("availability_rate")
        private Double availabilityRate;
        
        public BookAvailabilityDTO() {}
        
        public BookAvailabilityDTO(Map<String, Long> availability) {
            this.totalBooks = availability.getOrDefault("totalBooks", 0L);
            this.booksOnLoan = availability.getOrDefault("booksOnLoan", 0L);
            this.booksAvailable = availability.getOrDefault("booksAvailable", 0L);
            if (totalBooks > 0) {
                this.availabilityRate = (booksAvailable * 100.0) / totalBooks;
            } else {
                this.availabilityRate = 0.0;
            }
        }
        
        // Getters and Setters
        public Long getTotalBooks() { return totalBooks; }
        public void setTotalBooks(Long totalBooks) { this.totalBooks = totalBooks; }
        public Long getBooksOnLoan() { return booksOnLoan; }
        public void setBooksOnLoan(Long booksOnLoan) { this.booksOnLoan = booksOnLoan; }
        public Long getBooksAvailable() { return booksAvailable; }
        public void setBooksAvailable(Long booksAvailable) { this.booksAvailable = booksAvailable; }
        public Double getAvailabilityRate() { return availabilityRate; }
        public void setAvailabilityRate(Double availabilityRate) { this.availabilityRate = availabilityRate; }
    }
    
    // Inner class for book analytics
    public static class BookAnalyticsDTO {
        @JsonProperty("book_id")
        private Long bookId;
        
        @JsonProperty("title")
        private String title;
        
        @JsonProperty("author")
        private String author;
        
        @JsonProperty("genre")
        private String genre;
        
        @JsonProperty("total_loans")
        private Long totalLoans;
        
        public BookAnalyticsDTO() {}
        
        public BookAnalyticsDTO(BookAnalytics book) {
            this.bookId = book.getBookId();
            this.title = book.getTitle();
            this.author = book.getAuthor();
            this.genre = book.getGenre();
            this.totalLoans = book.getTotalLoans();
        }
        
        // Getters and Setters
        public Long getBookId() { return bookId; }
        public void setBookId(Long bookId) { this.bookId = bookId; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }
        public Long getTotalLoans() { return totalLoans; }
        public void setTotalLoans(Long totalLoans) { this.totalLoans = totalLoans; }
    }
    
    // Inner class for genre analytics
    public static class GenreAnalyticsDTO {
        @JsonProperty("genre")
        private String genre;
        
        @JsonProperty("total_books")
        private Long totalBooks;
        
        @JsonProperty("total_loans")
        private Long totalLoans;
        
        @JsonProperty("average_loans_per_book")
        private Double averageLoansPerBook;
        
        public GenreAnalyticsDTO() {}
        
        public GenreAnalyticsDTO(GenreAnalytics genre) {
            this.genre = genre.getGenre() != null ? genre.getGenre() : "Unspecified";
            this.totalBooks = genre.getTotalBooks();
            this.totalLoans = genre.getTotalLoans();
            this.averageLoansPerBook = genre.getAverageLoansPerBook();
        }
        
        // Getters and Setters
        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }
        public Long getTotalBooks() { return totalBooks; }
        public void setTotalBooks(Long totalBooks) { this.totalBooks = totalBooks; }
        public Long getTotalLoans() { return totalLoans; }
        public void setTotalLoans(Long totalLoans) { this.totalLoans = totalLoans; }
        public Double getAverageLoansPerBook() { return averageLoansPerBook; }
        public void setAverageLoansPerBook(Double averageLoansPerBook) { this.averageLoansPerBook = averageLoansPerBook; }
    }
    
    // Inner class for member analytics
    public static class MemberAnalyticsDTO {
        @JsonProperty("member_id")
        private Long memberId;
        
        @JsonProperty("name")
        private String name;
        
        @JsonProperty("membership_type")
        private String membershipType;
        
        @JsonProperty("total_loans")
        private Long totalLoans;
        
        @JsonProperty("active_loans")
        private Long activeLoans;
        
        @JsonProperty("returned_loans")
        private Long returnedLoans;
        
        public MemberAnalyticsDTO() {}
        
        public MemberAnalyticsDTO(MemberAnalytics member) {
            this.memberId = member.getMemberId();
            this.name = member.getName();
            this.membershipType = member.getMembershipType();
            this.totalLoans = member.getTotalLoans();
            this.activeLoans = member.getActiveLoans();
            this.returnedLoans = member.getReturnedLoans();
        }
        
        // Getters and Setters
        public Long getMemberId() { return memberId; }
        public void setMemberId(Long memberId) { this.memberId = memberId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getMembershipType() { return membershipType; }
        public void setMembershipType(String membershipType) { this.membershipType = membershipType; }
        public Long getTotalLoans() { return totalLoans; }
        public void setTotalLoans(Long totalLoans) { this.totalLoans = totalLoans; }
        public Long getActiveLoans() { return activeLoans; }
        public void setActiveLoans(Long activeLoans) { this.activeLoans = activeLoans; }
        public Long getReturnedLoans() { return returnedLoans; }
        public void setReturnedLoans(Long returnedLoans) { this.returnedLoans = returnedLoans; }
    }
    
    // Inner class for overdue loans
    public static class OverdueLoanDTO {
        @JsonProperty("loan_id")
        private Long loanId;
        
        @JsonProperty("book_title")
        private String bookTitle;
        
        @JsonProperty("member_name")
        private String memberName;
        
        @JsonProperty("loan_date")
        private String loanDate;
        
        @JsonProperty("days_overdue")
        private Long daysOverdue;
        
        public OverdueLoanDTO() {}
        
        // Getters and Setters
        public Long getLoanId() { return loanId; }
        public void setLoanId(Long loanId) { this.loanId = loanId; }
        public String getBookTitle() { return bookTitle; }
        public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
        public String getMemberName() { return memberName; }
        public void setMemberName(String memberName) { this.memberName = memberName; }
        public String getLoanDate() { return loanDate; }
        public void setLoanDate(String loanDate) { this.loanDate = loanDate; }
        public Long getDaysOverdue() { return daysOverdue; }
        public void setDaysOverdue(Long daysOverdue) { this.daysOverdue = daysOverdue; }
    }
    
    // Inner class for membership type info
    public static class MembershipTypeInfo {
        @JsonProperty("count")
        private Long count;
        
        @JsonProperty("percentage")
        private Double percentage;
        
        public MembershipTypeInfo() {}
        
        public MembershipTypeInfo(Long count, Double percentage) {
            this.count = count;
            this.percentage = percentage;
        }
        
        // Getters and Setters
        public Long getCount() { return count; }
        public void setCount(Long count) { this.count = count; }
        public Double getPercentage() { return percentage; }
        public void setPercentage(Double percentage) { this.percentage = percentage; }
    }
    
    // Main class Getters and Setters
    public ReportMetadata getReportMetadata() { return reportMetadata; }
    public void setReportMetadata(ReportMetadata reportMetadata) { this.reportMetadata = reportMetadata; }
    public LoanStatisticsDTO getLoanStatistics() { return loanStatistics; }
    public void setLoanStatistics(LoanStatisticsDTO loanStatistics) { this.loanStatistics = loanStatistics; }
    public BookAvailabilityDTO getBookAvailability() { return bookAvailability; }
    public void setBookAvailability(BookAvailabilityDTO bookAvailability) { this.bookAvailability = bookAvailability; }
    public List<BookAnalyticsDTO> getTopBorrowedBooks() { return topBorrowedBooks; }
    public void setTopBorrowedBooks(List<BookAnalyticsDTO> topBorrowedBooks) { this.topBorrowedBooks = topBorrowedBooks; }
    public List<GenreAnalyticsDTO> getGenreAnalytics() { return genreAnalytics; }
    public void setGenreAnalytics(List<GenreAnalyticsDTO> genreAnalytics) { this.genreAnalytics = genreAnalytics; }
    public List<MemberAnalyticsDTO> getTopActiveMembers() { return topActiveMembers; }
    public void setTopActiveMembers(List<MemberAnalyticsDTO> topActiveMembers) { this.topActiveMembers = topActiveMembers; }
    public Map<String, MembershipTypeInfo> getMembershipDistribution() { return membershipDistribution; }
    public void setMembershipDistribution(Map<String, MembershipTypeInfo> membershipDistribution) { this.membershipDistribution = membershipDistribution; }
    public List<OverdueLoanDTO> getOverdueLoans() { return overdueLoans; }
    public void setOverdueLoans(List<OverdueLoanDTO> overdueLoans) { this.overdueLoans = overdueLoans; }
    public List<BookAnalyticsDTO> getNeverBorrowedBooks() { return neverBorrowedBooks; }
    public void setNeverBorrowedBooks(List<BookAnalyticsDTO> neverBorrowedBooks) { this.neverBorrowedBooks = neverBorrowedBooks; }
}
