package com.library.model.analytics;

/**
 * DTO class to hold analytics data for members
 */
public class MemberAnalytics {
    
    private Long memberId;
    private String name;
    private String membershipType;
    private Long totalLoans;
    private Long activeLoans;
    private Long returnedLoans;
    private Double activityScore;
    
    public MemberAnalytics() {
    }
    
    public MemberAnalytics(Long memberId, String name, String membershipType, Long totalLoans) {
        this.memberId = memberId;
        this.name = name;
        this.membershipType = membershipType;
        this.totalLoans = totalLoans;
        this.activeLoans = 0L;
        this.returnedLoans = 0L;
    }
    
    public MemberAnalytics(Long memberId, String name, String membershipType, 
                          Long totalLoans, Long activeLoans, Long returnedLoans) {
        this.memberId = memberId;
        this.name = name;
        this.membershipType = membershipType;
        this.totalLoans = totalLoans;
        this.activeLoans = activeLoans;
        this.returnedLoans = returnedLoans;
    }
    
    // Getters and Setters
    public Long getMemberId() {
        return memberId;
    }
    
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getMembershipType() {
        return membershipType;
    }
    
    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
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
    
    public Long getReturnedLoans() {
        return returnedLoans;
    }
    
    public void setReturnedLoans(Long returnedLoans) {
        this.returnedLoans = returnedLoans;
    }
    
    public Double getActivityScore() {
        return activityScore;
    }
    
    public void setActivityScore(Double activityScore) {
        this.activityScore = activityScore;
    }
    
    @Override
    public String toString() {
        return "MemberAnalytics{" +
                "memberId=" + memberId +
                ", name='" + name + '\'' +
                ", membershipType='" + membershipType + '\'' +
                ", totalLoans=" + totalLoans +
                ", activeLoans=" + activeLoans +
                ", returnedLoans=" + returnedLoans +
                ", activityScore=" + activityScore +
                '}';
    }
}
