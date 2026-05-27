package com.library.dao;

import com.library.model.Loan;
import com.library.model.analytics.*;
import com.library.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * DAO class for performing analytics queries on library entities
 */
public class AnalyticsDAO {
    
    /**
     * Get analytics for the most borrowed books
     * @param limit Maximum number of books to return
     * @return List of BookAnalytics objects
     */
    public List<BookAnalytics> getMostBorrowedBooks(int limit) {
        List<BookAnalytics> analytics = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT b.id, b.title, b.author, b.genre, COUNT(l.id) as loanCount " +
                        "FROM Book b LEFT JOIN b.loans l " +
                        "GROUP BY b.id, b.title, b.author, b.genre " +
                        "ORDER BY loanCount DESC";
            
            Query<?> query = session.createQuery(hql);
            query.setMaxResults(limit);
            
            List<?> results = query.list();
            for (Object obj : results) {
                Object[] row = (Object[]) obj;
                Long bookId = (Long) row[0];
                String title = (String) row[1];
                String author = (String) row[2];
                String genre = (String) row[3];
                Long totalLoans = (Long) row[4];
                
                BookAnalytics bookAnalytics = new BookAnalytics(bookId, title, author, genre, totalLoans);
                analytics.add(bookAnalytics);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return analytics;
    }
    
    /**
     * Get analytics for books by genre
     * @return List of GenreAnalytics objects
     */
    public List<GenreAnalytics> getBooksByGenre() {
        List<GenreAnalytics> analytics = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT b.genre, COUNT(DISTINCT b.id), COUNT(l.id) " +
                        "FROM Book b LEFT JOIN b.loans l " +
                        "GROUP BY b.genre " +
                        "ORDER BY COUNT(l.id) DESC";
            
            Query<?> query = session.createQuery(hql);
            List<?> results = query.list();
            
            for (Object obj : results) {
                Object[] row = (Object[]) obj;
                String genre = (String) row[0];
                Long totalBooks = (Long) row[1];
                Long totalLoans = (Long) row[2];
                
                GenreAnalytics genreAnalytics = new GenreAnalytics(genre, totalBooks, totalLoans);
                analytics.add(genreAnalytics);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return analytics;
    }
    
    /**
     * Get analytics for most active members
     * @param limit Maximum number of members to return
     * @return List of MemberAnalytics objects
     */
    public List<MemberAnalytics> getMostActiveMembers(int limit) {
        List<MemberAnalytics> analytics = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT m.id, m.name, m.membershipType, " +
                        "COUNT(l.id) as totalLoans, " +
                        "SUM(CASE WHEN l.returnDate IS NULL THEN 1 ELSE 0 END) as activeLoans, " +
                        "SUM(CASE WHEN l.returnDate IS NOT NULL THEN 1 ELSE 0 END) as returnedLoans " +
                        "FROM Member m LEFT JOIN m.loans l " +
                        "GROUP BY m.id, m.name, m.membershipType " +
                        "ORDER BY totalLoans DESC";
            
            Query<?> query = session.createQuery(hql);
            query.setMaxResults(limit);
            
            List<?> results = query.list();
            for (Object obj : results) {
                Object[] row = (Object[]) obj;
                Long memberId = (Long) row[0];
                String name = (String) row[1];
                String membershipType = (String) row[2];
                Long totalLoans = (Long) row[3];
                Long activeLoans = row[4] != null ? (Long) row[4] : 0L;
                Long returnedLoans = row[5] != null ? (Long) row[5] : 0L;
                
                MemberAnalytics memberAnalytics = new MemberAnalytics(
                    memberId, name, membershipType, totalLoans, activeLoans, returnedLoans);
                analytics.add(memberAnalytics);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return analytics;
    }
    
    /**
     * Get overall loan statistics
     * @return LoanStatistics object
     */
    public LoanStatistics getLoanStatistics() {
        LoanStatistics statistics = new LoanStatistics();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Get total, active, and returned loans
            String hql = "SELECT COUNT(l.id), " +
                        "SUM(CASE WHEN l.returnDate IS NULL THEN 1 ELSE 0 END), " +
                        "SUM(CASE WHEN l.returnDate IS NOT NULL THEN 1 ELSE 0 END) " +
                        "FROM Loan l";
            
            Query<?> query = session.createQuery(hql);
            Object[] result = (Object[]) query.uniqueResult();
            
            Long totalLoans = (Long) result[0];
            Long activeLoans = result[1] != null ? (Long) result[1] : 0L;
            Long returnedLoans = result[2] != null ? (Long) result[2] : 0L;
            
            statistics = new LoanStatistics(totalLoans, activeLoans, returnedLoans);
            
            // Calculate average loan duration for returned books
            String durationHql = "SELECT l FROM Loan l WHERE l.returnDate IS NOT NULL";
            Query<Loan> durationQuery = session.createQuery(durationHql, Loan.class);
            List<Loan> returnedLoansList = durationQuery.list();
            
            if (!returnedLoansList.isEmpty()) {
                double totalDuration = 0;
                for (Loan loan : returnedLoansList) {
                    long duration = ChronoUnit.DAYS.between(loan.getLoanDate(), loan.getReturnDate());
                    totalDuration += duration;
                }
                statistics.setAverageLoanDuration(totalDuration / returnedLoansList.size());
            }
            
            // Calculate overdue loans (assuming 14 days loan period)
            String overdueHql = "SELECT COUNT(l.id) FROM Loan l " +
                               "WHERE l.returnDate IS NULL AND l.loanDate < :overdueDate";
            Query<?> overdueQuery = session.createQuery(overdueHql);
            overdueQuery.setParameter("overdueDate", LocalDate.now().minusDays(14));
            Long overdueCount = (Long) overdueQuery.uniqueResult();
            statistics.setOverdueLoans(overdueCount);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return statistics;
    }
    
    /**
     * Get member analytics by membership type
     * @return Map of membership type to count
     */
    public Map<String, Long> getMembersByMembershipType() {
        Map<String, Long> membershipStats = new HashMap<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT m.membershipType, COUNT(m.id) " +
                        "FROM Member m " +
                        "GROUP BY m.membershipType " +
                        "ORDER BY COUNT(m.id) DESC";
            
            Query<?> query = session.createQuery(hql);
            List<?> results = query.list();
            
            for (Object obj : results) {
                Object[] row = (Object[]) obj;
                String membershipType = (String) row[0];
                Long count = (Long) row[1];
                membershipStats.put(membershipType, count);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return membershipStats;
    }
    
    /**
     * Get book availability statistics
     * @return Map with total books, available books, and on-loan books
     */
    public Map<String, Long> getBookAvailabilityStatistics() {
        Map<String, Long> availabilityStats = new HashMap<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Total books
            String totalHql = "SELECT COUNT(b.id) FROM Book b";
            Query<?> totalQuery = session.createQuery(totalHql);
            Long totalBooks = (Long) totalQuery.uniqueResult();
            availabilityStats.put("totalBooks", totalBooks);
            
            // Books currently on loan
            String onLoanHql = "SELECT COUNT(DISTINCT l.book.id) FROM Loan l WHERE l.returnDate IS NULL";
            Query<?> onLoanQuery = session.createQuery(onLoanHql);
            Long booksOnLoan = (Long) onLoanQuery.uniqueResult();
            availabilityStats.put("booksOnLoan", booksOnLoan);
            
            // Available books
            availabilityStats.put("booksAvailable", totalBooks - booksOnLoan);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return availabilityStats;
    }
    
    /**
     * Get books that have never been borrowed
     * @return List of BookAnalytics for never-borrowed books
     */
    public List<BookAnalytics> getNeverBorrowedBooks() {
        List<BookAnalytics> analytics = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT b.id, b.title, b.author, b.genre " +
                        "FROM Book b " +
                        "WHERE b.id NOT IN (SELECT DISTINCT l.book.id FROM Loan l)";
            
            Query<?> query = session.createQuery(hql);
            List<?> results = query.list();
            
            for (Object obj : results) {
                Object[] row = (Object[]) obj;
                Long bookId = (Long) row[0];
                String title = (String) row[1];
                String author = (String) row[2];
                String genre = (String) row[3];
                
                BookAnalytics bookAnalytics = new BookAnalytics(bookId, title, author, genre, 0L);
                analytics.add(bookAnalytics);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return analytics;
    }
    
    /**
     * Get currently overdue loans
     * @param daysOverdue Number of days after which a loan is considered overdue
     * @return List of overdue Loan objects
     */
    public List<Loan> getOverdueLoans(int daysOverdue) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Loan l WHERE l.returnDate IS NULL AND l.loanDate < :overdueDate";
            Query<Loan> query = session.createQuery(hql, Loan.class);
            query.setParameter("overdueDate", LocalDate.now().minusDays(daysOverdue));
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
