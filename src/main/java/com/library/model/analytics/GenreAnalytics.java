package com.library.model.analytics;

/**
 * DTO class to hold analytics data for book genres
 */
public class GenreAnalytics {
    
    private String genre;
    private Long totalBooks;
    private Long totalLoans;
    private Double averageLoansPerBook;
    
    public GenreAnalytics() {
    }
    
    public GenreAnalytics(String genre, Long totalBooks, Long totalLoans) {
        this.genre = genre;
        this.totalBooks = totalBooks;
        this.totalLoans = totalLoans;
        this.averageLoansPerBook = totalBooks > 0 ? (double) totalLoans / totalBooks : 0.0;
    }
    
    // Getters and Setters
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public Long getTotalBooks() {
        return totalBooks;
    }
    
    public void setTotalBooks(Long totalBooks) {
        this.totalBooks = totalBooks;
    }
    
    public Long getTotalLoans() {
        return totalLoans;
    }
    
    public void setTotalLoans(Long totalLoans) {
        this.totalLoans = totalLoans;
    }
    
    public Double getAverageLoansPerBook() {
        return averageLoansPerBook;
    }
    
    public void setAverageLoansPerBook(Double averageLoansPerBook) {
        this.averageLoansPerBook = averageLoansPerBook;
    }
    
    @Override
    public String toString() {
        return "GenreAnalytics{" +
                "genre='" + genre + '\'' +
                ", totalBooks=" + totalBooks +
                ", totalLoans=" + totalLoans +
                ", averageLoansPerBook=" + averageLoansPerBook +
                '}';
    }
}
