package com.library;

import com.library.service.AnalyticsService;
import com.library.dao.BookDAO;
import com.library.dao.MemberDAO;
import com.library.dao.LoanDAO;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Loan;
import com.library.util.HibernateUtil;

import java.time.LocalDate;

/**
 * Demo class to showcase the Entity Analytics Report functionality
 * This class populates sample data and demonstrates all analytics features
 */
public class AnalyticsDemo {
    
    public static void main(String[] args) {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("  LIBRARY ANALYTICS SYSTEM - DEMONSTRATION");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        try {
            // Uncomment the following line to populate sample data
            // populateSampleData();
            
            // Create analytics service
            AnalyticsService analyticsService = new AnalyticsService();
            
            // Display comprehensive analytics dashboard
            System.out.println("Generating Comprehensive Analytics Report...\n");
            analyticsService.displayAnalyticsDashboard();
            
            // Alternative: Display quick summary only
            // analyticsService.displayQuickSummary();
            
            System.out.println("\n═══════════════════════════════════════════════════════════");
            System.out.println("  Analytics Report Generated Successfully!");
            System.out.println("═══════════════════════════════════════════════════════════\n");
            
        } catch (Exception e) {
            System.err.println("Error generating analytics: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
    
    /**
     * Populate sample data for demonstration purposes
     * WARNING: This will add data to your database
     */
    private static void populateSampleData() {
        System.out.println("Populating sample data...\n");
        
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        LoanDAO loanDAO = new LoanDAO();
        
        // Create sample books
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "Classic Fiction");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "Classic Fiction");
        Book book3 = new Book("1984", "George Orwell", "Dystopian");
        Book book4 = new Book("Pride and Prejudice", "Jane Austen", "Romance");
        Book book5 = new Book("The Catcher in the Rye", "J.D. Salinger", "Coming-of-age");
        Book book6 = new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "Fantasy");
        Book book7 = new Book("The Lord of the Rings", "J.R.R. Tolkien", "Fantasy");
        Book book8 = new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy");
        Book book9 = new Book("Moby Dick", "Herman Melville", "Adventure");
        Book book10 = new Book("War and Peace", "Leo Tolstoy", "Historical Fiction");
        
        bookDAO.saveBook(book1);
        bookDAO.saveBook(book2);
        bookDAO.saveBook(book3);
        bookDAO.saveBook(book4);
        bookDAO.saveBook(book5);
        bookDAO.saveBook(book6);
        bookDAO.saveBook(book7);
        bookDAO.saveBook(book8);
        bookDAO.saveBook(book9);
        bookDAO.saveBook(book10);
        
        // Create sample members
        Member member1 = new Member("John Smith", "Premium", "555-0101");
        Member member2 = new Member("Emma Johnson", "Standard", "555-0102");
        Member member3 = new Member("Michael Brown", "Premium", "555-0103");
        Member member4 = new Member("Sarah Davis", "Standard", "555-0104");
        Member member5 = new Member("David Wilson", "Premium", "555-0105");
        
        memberDAO.saveMember(member1);
        memberDAO.saveMember(member2);
        memberDAO.saveMember(member3);
        memberDAO.saveMember(member4);
        memberDAO.saveMember(member5);
        
        // Create sample loans with various dates
        // Active loans (not returned yet)
        Loan loan1 = new Loan(book1, member1, LocalDate.now().minusDays(5));
        Loan loan2 = new Loan(book3, member2, LocalDate.now().minusDays(3));
        Loan loan3 = new Loan(book6, member3, LocalDate.now().minusDays(20)); // Overdue
        Loan loan4 = new Loan(book7, member4, LocalDate.now().minusDays(16)); // Overdue
        
        // Returned loans
        Loan loan5 = new Loan(book1, member1, LocalDate.now().minusDays(30), LocalDate.now().minusDays(23));
        Loan loan6 = new Loan(book2, member2, LocalDate.now().minusDays(25), LocalDate.now().minusDays(18));
        Loan loan7 = new Loan(book3, member3, LocalDate.now().minusDays(40), LocalDate.now().minusDays(33));
        Loan loan8 = new Loan(book4, member4, LocalDate.now().minusDays(35), LocalDate.now().minusDays(28));
        Loan loan9 = new Loan(book5, member5, LocalDate.now().minusDays(45), LocalDate.now().minusDays(38));
        Loan loan10 = new Loan(book6, member1, LocalDate.now().minusDays(50), LocalDate.now().minusDays(43));
        Loan loan11 = new Loan(book7, member2, LocalDate.now().minusDays(55), LocalDate.now().minusDays(48));
        Loan loan12 = new Loan(book1, member3, LocalDate.now().minusDays(60), LocalDate.now().minusDays(53));
        
        loanDAO.saveLoan(loan1);
        loanDAO.saveLoan(loan2);
        loanDAO.saveLoan(loan3);
        loanDAO.saveLoan(loan4);
        loanDAO.saveLoan(loan5);
        loanDAO.saveLoan(loan6);
        loanDAO.saveLoan(loan7);
        loanDAO.saveLoan(loan8);
        loanDAO.saveLoan(loan9);
        loanDAO.saveLoan(loan10);
        loanDAO.saveLoan(loan11);
        loanDAO.saveLoan(loan12);
        
        System.out.println("Sample data populated successfully!");
        System.out.println("  - 10 Books added");
        System.out.println("  - 5 Members added");
        System.out.println("  - 12 Loans created (4 active, 8 returned, 2 overdue)\n");
    }
}
