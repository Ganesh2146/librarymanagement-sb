package com.library.service;

import com.library.dao.BookDAO;
import com.library.dao.LoanDAO;
import com.library.dao.MemberDAO;
import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;

import java.time.LocalDate;
import java.util.List;

public class LibraryService {
    
    private BookDAO bookDAO;
    private MemberDAO memberDAO;
    private LoanDAO loanDAO;
    
    public LibraryService() {
        this.bookDAO = new BookDAO();
        this.memberDAO = new MemberDAO();
        this.loanDAO = new LoanDAO();
    }
    
    /**
     * Required Functionality 1:
     * Retrieve all books currently on loan along with the member's name and loan date.
     */
    public void displayBooksOnLoan() {
        System.out.println("\n========== BOOKS CURRENTLY ON LOAN ==========");
        List<Loan> loansOnLoan = loanDAO.getBooksOnLoan();
        
        if (loansOnLoan == null || loansOnLoan.isEmpty()) {
            System.out.println("No books are currently on loan.");
            return;
        }
        
        System.out.printf("%-5s %-30s %-25s %-15s%n", 
                "ID", "Book Title", "Member Name", "Loan Date");
        System.out.println("--------------------------------------------------------------------------------");
        
        for (Loan loan : loansOnLoan) {
            System.out.printf("%-5d %-30s %-25s %-15s%n",
                    loan.getId(),
                    loan.getBook().getTitle(),
                    loan.getMember().getName(),
                    loan.getLoanDate());
        }
        System.out.println("================================================================================\n");
    }
    
    /**
     * Required Functionality 2:
     * Add a new loan record into the database, linking it to the respective book and member.
     * @param bookId The ID of the book to be loaned
     * @param memberId The ID of the member borrowing the book
     * @return true if the loan was created successfully, false otherwise
     */
    public boolean addNewLoan(Long bookId, Long memberId) {
        try {
            // Get the book and member from database
            Book book = bookDAO.getBookById(bookId);
            Member member = memberDAO.getMemberById(memberId);
            
            if (book == null) {
                System.out.println("Error: Book with ID " + bookId + " not found!");
                return false;
            }
            
            if (member == null) {
                System.out.println("Error: Member with ID " + memberId + " not found!");
                return false;
            }
            
            // Check if the book is already on loan
            List<Loan> existingLoans = loanDAO.getLoansByBook(bookId);
            for (Loan loan : existingLoans) {
                if (loan.isOnLoan()) {
                    System.out.println("Error: Book '" + book.getTitle() + "' is already on loan!");
                    return false;
                }
            }
            
            // Create new loan with current date
            Loan newLoan = new Loan(book, member, LocalDate.now());
            loanDAO.saveLoan(newLoan);
            
            System.out.println("\n========== LOAN CREATED SUCCESSFULLY ==========");
            System.out.println("Book: " + book.getTitle());
            System.out.println("Member: " + member.getName());
            System.out.println("Loan Date: " + newLoan.getLoanDate());
            System.out.println("===============================================\n");
            
            return true;
        } catch (Exception e) {
            System.out.println("Error creating loan: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Required Functionality 3:
     * Remove a book from the database.
     * @param bookId The ID of the book to be removed
     * @return true if the book was deleted successfully, false otherwise
     */
    public boolean removeBook(Long bookId) {
        try {
            Book book = bookDAO.getBookById(bookId);
            
            if (book == null) {
                System.out.println("Error: Book with ID " + bookId + " not found!");
                return false;
            }
            
            // Check if the book has any active loans
            List<Loan> bookLoans = loanDAO.getLoansByBook(bookId);
            for (Loan loan : bookLoans) {
                if (loan.isOnLoan()) {
                    System.out.println("Error: Cannot delete book '" + book.getTitle() + 
                            "' because it is currently on loan!");
                    return false;
                }
            }
            
            System.out.println("\n========== DELETING BOOK ==========");
            System.out.println("Book ID: " + book.getId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            
            bookDAO.deleteBook(bookId);
            
            System.out.println("Book deleted successfully!");
            System.out.println("===================================\n");
            
            return true;
        } catch (Exception e) {
            System.out.println("Error removing book: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    // Additional helper methods
    
    public void addBook(String title, String author, String genre) {
        Book book = new Book(title, author, genre);
        bookDAO.saveBook(book);
        System.out.println("Book added: " + title);
    }
    
    public void addMember(String name, String membershipType, String contactNumber) {
        Member member = new Member(name, membershipType, contactNumber);
        memberDAO.saveMember(member);
        System.out.println("Member added: " + name);
    }
    
    public void returnBook(Long loanId) {
        Loan loan = loanDAO.getLoanById(loanId);
        if (loan != null && loan.isOnLoan()) {
            loan.setReturnDate(LocalDate.now());
            loanDAO.updateLoan(loan);
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Error: Loan not found or book already returned!");
        }
    }
    
    public void displayAllBooks() {
        List<Book> books = bookDAO.getAllBooks();
        System.out.println("\n========== ALL BOOKS ==========");
        if (books == null || books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.printf("%-5s %-30s %-25s %-15s%n", "ID", "Title", "Author", "Genre");
            System.out.println("--------------------------------------------------------------------------------");
            for (Book book : books) {
                System.out.printf("%-5d %-30s %-25s %-15s%n",
                        book.getId(), book.getTitle(), book.getAuthor(), book.getGenre());
            }
        }
        System.out.println("===============================\n");
    }
    
    public void displayAllMembers() {
        List<Member> members = memberDAO.getAllMembers();
        System.out.println("\n========== ALL MEMBERS ==========");
        if (members == null || members.isEmpty()) {
            System.out.println("No members registered.");
        } else {
            System.out.printf("%-5s %-25s %-20s %-15s%n", "ID", "Name", "Membership Type", "Contact");
            System.out.println("--------------------------------------------------------------------------------");
            for (Member member : members) {
                System.out.printf("%-5d %-25s %-20s %-15s%n",
                        member.getId(), member.getName(), 
                        member.getMembershipType(), member.getContactNumber());
            }
        }
        System.out.println("=================================\n");
    }
    
    public void displayAllLoans() {
        List<Loan> loans = loanDAO.getAllLoans();
        System.out.println("\n========== ALL LOANS ==========");
        if (loans == null || loans.isEmpty()) {
            System.out.println("No loan records found.");
        } else {
            System.out.printf("%-5s %-30s %-25s %-15s %-15s%n", 
                    "ID", "Book Title", "Member Name", "Loan Date", "Return Date");
            System.out.println("--------------------------------------------------------------------------------------------");
            for (Loan loan : loans) {
                String returnDate = loan.getReturnDate() != null ? loan.getReturnDate().toString() : "Not Returned";
                System.out.printf("%-5d %-30s %-25s %-15s %-15s%n",
                        loan.getId(),
                        loan.getBook().getTitle(),
                        loan.getMember().getName(),
                        loan.getLoanDate(),
                        returnDate);
            }
        }
        System.out.println("============================================================================================\n");
    }
}
