package com.library.model.analytics;

/**
 * DTO class to hold analytics data for books
 */
public class BookAnalytics {
    
    private Long bookId;
    private String title;
    private String author;
    private String genre;
    private Long totalLoans;
    private Long activeLoans;
    private Double popularityScore;
    
    public BookAnalytics() {
    }
    
    public BookAnalytics(Long bookId, String title, String author, String genre, Long totalLoans) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalLoans = totalLoans;
        this.activeLoans = 0L;
    }
    
    public BookAnalytics(Long bookId, String title, String author, String genre, Long totalLoans, Long activeLoans) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalLoans = totalLoans;
        this.activeLoans = activeLoans;
    }
    
    // Getters and Setters
    public Long getBookId() {
        return bookId;
    }
    
    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public Long getTotalLoans() {
        return totalLoans;
    }
    
    public void setTotalLoans(Long totalLoans) {
        this.totalLoans = totalLoans;
    }
    
    public Long getActiveLoans() {
        return activeLoans;
    }
    
    public void setActiveLoans(Long activeLoans) {
        this.activeLoans = activeLoans;
    }
    
    public Double getPopularityScore() {
        return popularityScore;
    }
    
    public void setPopularityScore(Double popularityScore) {
        this.popularityScore = popularityScore;
    }
    
    @Override
    public String toString() {
        return "BookAnalytics{" +
                "bookId=" + bookId +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", totalLoans=" + totalLoans +
                ", activeLoans=" + activeLoans +
                ", popularityScore=" + popularityScore +
                '}';
    }
}
