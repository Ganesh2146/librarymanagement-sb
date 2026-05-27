package com.library;

import com.library.service.LibraryService;
import com.library.service.AnalyticsService;
import com.library.util.HibernateUtil;
import java.util.Scanner;

public class LibraryManagementApp {
    
    private static LibraryService libraryService = new LibraryService();
    private static AnalyticsService analyticsService = new AnalyticsService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("\n=======================================================");
        System.out.println("     LIBRARY MANAGEMENT SYSTEM - INTERACTIVE MODE");
        System.out.println("=======================================================\n");
        
        try {
            boolean running = true;
            
            while (running) {
                displayMenu();
                int choice = getIntInput("Enter your choice: ");
                System.out.println();
                
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        addMember();
                        break;
                    case 3:
                        createLoan();
                        break;
                    case 4:
                        viewBooksOnLoan();
                        break;
                    case 5:
                        returnBook();
                        break;
                    case 6:
                        deleteBook();
                        break;
                    case 7:
                        viewAllBooks();
                        break;
                    case 8:
                        viewAllMembers();
                        break;
                    case 9:
                        viewAllLoans();
                        break;
                    case 10:
                        viewAnalyticsDashboard();
                        break;
                    case 11:
                        viewQuickAnalyticsSummary();
                        break;
                    case 12:
                        System.out.println("=======================================================");
                        System.out.println("Thank you for using Library Management System!");
                        System.out.println("=======================================================\n");
                        running = false;
                        break;
                    default:
                        System.out.println("❌ Invalid choice! Please enter a number between 1-12.\n");
                }
                
                if (running) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
            HibernateUtil.shutdown();
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║           LIBRARY MANAGEMENT SYSTEM MENU              ║");
        System.out.println("╠═══════════════════════════════════════════════════════╣");
        System.out.println("║  1. Add New Book                                      ║");
        System.out.println("║  2. Add New Member                                    ║");
        System.out.println("║  3. Create Loan (Issue Book)                          ║");
        System.out.println("║  4. View Books Currently On Loan                      ║");
        System.out.println("║  5. Return Book                                       ║");
        System.out.println("║  6. Delete Book                                       ║");
        System.out.println("║  7. View All Books                                    ║");
        System.out.println("║  8. View All Members                                  ║");
        System.out.println("║  9. View All Loans                                    ║");
        System.out.println("║ 10. View Analytics Dashboard  📊                      ║");
        System.out.println("║ 11. View Quick Analytics Summary                      ║");
        System.out.println("║ 12. Exit                                              ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
    }
    
    private static void addBook() {
        System.out.println("=======================================================");
        System.out.println("                    ADD NEW BOOK");
        System.out.println("=======================================================");
        
        String title = getStringInput("Enter book title: ");
        String author = getStringInput("Enter author name: ");
        String genre = getStringInput("Enter genre: ");
        
        libraryService.addBook(title, author, genre);
        System.out.println("\n✅ Book added successfully!");
    }
    
    private static void addMember() {
        System.out.println("=======================================================");
        System.out.println("                   ADD NEW MEMBER");
        System.out.println("=======================================================");
        
        String name = getStringInput("Enter member name: ");
        String membershipType = getStringInput("Enter membership type (Premium/Standard): ");
        String contactNumber = getStringInput("Enter contact number: ");
        
        libraryService.addMember(name, membershipType, contactNumber);
        System.out.println("\n✅ Member added successfully!");
    }
    
    private static void createLoan() {
        System.out.println("=======================================================");
        System.out.println("              CREATE LOAN (ISSUE BOOK)");
        System.out.println("=======================================================");
        
        libraryService.displayAllBooks();
        long bookId = getLongInput("\nEnter Book ID to loan: ");
        
        libraryService.displayAllMembers();
        long memberId = getLongInput("\nEnter Member ID: ");
        
        boolean success = libraryService.addNewLoan(bookId, memberId);
        if (success) {
            System.out.println("\n✅ Loan created successfully!");
        } else {
            System.out.println("\n❌ Failed to create loan. Please check the error message above.");
        }
    }
    
    private static void viewBooksOnLoan() {
        System.out.println("=======================================================");
        System.out.println("           BOOKS CURRENTLY ON LOAN");
        System.out.println("=======================================================");
        libraryService.displayBooksOnLoan();
    }
    
    private static void returnBook() {
        System.out.println("=======================================================");
        System.out.println("                   RETURN BOOK");
        System.out.println("=======================================================");
        
        libraryService.displayBooksOnLoan();
        long loanId = getLongInput("\nEnter Loan ID to return: ");
        
        libraryService.returnBook(loanId);
    }
    
    private static void deleteBook() {
        System.out.println("=======================================================");
        System.out.println("                   DELETE BOOK");
        System.out.println("=======================================================");
        
        libraryService.displayAllBooks();
        long bookId = getLongInput("\nEnter Book ID to delete: ");
        
        String confirm = getStringInput("Are you sure you want to delete this book? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            boolean success = libraryService.removeBook(bookId);
            if (success) {
                System.out.println("\n✅ Book deleted successfully!");
            } else {
                System.out.println("\n❌ Failed to delete book. Please check the error message above.");
            }
        } else {
            System.out.println("\n❌ Book deletion cancelled.");
        }
    }
    
    private static void viewAllBooks() {
        System.out.println("=======================================================");
        System.out.println("                   ALL BOOKS");
        System.out.println("=======================================================");
        libraryService.displayAllBooks();
    }
    
    private static void viewAllMembers() {
        System.out.println("=======================================================");
        System.out.println("                  ALL MEMBERS");
        System.out.println("=======================================================");
        libraryService.displayAllMembers();
    }
    
    private static void viewAllLoans() {
        System.out.println("=======================================================");
        System.out.println("                   ALL LOANS");
        System.out.println("=======================================================");
        libraryService.displayAllLoans();
    }
    
    private static void viewAnalyticsDashboard() {
        System.out.println("=======================================================");
        System.out.println("              ANALYTICS DASHBOARD");
        System.out.println("=======================================================");
        analyticsService.displayAnalyticsDashboard();
    }
    
    private static void viewQuickAnalyticsSummary() {
        System.out.println("=======================================================");
        System.out.println("            QUICK ANALYTICS SUMMARY");
        System.out.println("=======================================================");
        analyticsService.displayQuickSummary();
    }
    
    // Input helper methods
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                long value = Long.parseLong(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a valid number.");
            }
        }
    }
}
