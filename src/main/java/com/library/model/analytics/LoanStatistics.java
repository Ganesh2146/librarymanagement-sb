package com.library.model.analytics;

/**
 * DTO class to hold overall loan statistics
 */
public class LoanStatistics {
    
    private Long totalLoans;
    private Long activeLoans;
    private Long returnedLoans;
    private Double returnRate;
    private Double averageLoanDuration;
    private Long overdueLoans;
    
    public LoanStatistics() {
    }
    
    public LoanStatistics(Long totalLoans, Long activeLoans, Long returnedLoans) {
        this.totalLoans = totalLoans;
        this.activeLoans = activeLoans;
        this.returnedLoans = returnedLoans;
        this.returnRate = totalLoans > 0 ? ((double) returnedLoans / totalLoans) * 100 : 0.0;
        this.overdueLoans = 0L;
    }
    
    // Getters and Setters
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
    
    public Long getReturnedLoans() {
        return returnedLoans;
    }
    
    public void setReturnedLoans(Long returnedLoans) {
        this.returnedLoans = returnedLoans;
    }
    
    public Double getReturnRate() {
        return returnRate;
    }
    
    public void setReturnRate(Double returnRate) {
        this.returnRate = returnRate;
    }
    
    public Double getAverageLoanDuration() {
        return averageLoanDuration;
    }
    
    public void setAverageLoanDuration(Double averageLoanDuration) {
        this.averageLoanDuration = averageLoanDuration;
    }
    
    public Long getOverdueLoans() {
        return overdueLoans;
    }
    
    public void setOverdueLoans(Long overdueLoans) {
        this.overdueLoans = overdueLoans;
    }
    
    @Override
    public String toString() {
        return "LoanStatistics{" +
                "totalLoans=" + totalLoans +
                ", activeLoans=" + activeLoans +
                ", returnedLoans=" + returnedLoans +
                ", returnRate=" + returnRate +
                ", averageLoanDuration=" + averageLoanDuration +
                ", overdueLoans=" + overdueLoans +
                '}';
    }
}
