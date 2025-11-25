// File: Main.java
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application entry point for the Library Management System.
 * Provides a comprehensive console-based interface for library operations.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static ILibraryService library;
    private static String currentUserId = null;
    private static boolean isLibrarian = false;

    public static void main(String[] args) {
        library = new LibraryService();
        initializeSampleData();
        
        printWelcomeBanner();
        
        while (true) {
            try {
                if (currentUserId == null) {
                    showLoginMenu();
                } else if (isLibrarian) {
                    showLibrarianMenu();
                } else {
                    showMemberMenu();
                }
            } catch (LibraryException e) {
                System.out.println("\n⚠ Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("\n⚠ Invalid input. Please enter a number.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n⚠ Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void printWelcomeBanner() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                              ║");
        System.out.println("║            📚 LIBRARY MANAGEMENT SYSTEM 📚                   ║");
        System.out.println("║                                                              ║");
        System.out.println("║          Advanced Book & Member Management                   ║");
        System.out.println("║                    Version 2.0                               ║");
        System.out.println("║                                                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }

    private static void showLoginMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                       LOGIN MENU                             ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Login as Member                                          ║");
        System.out.println("║  2. Login as Librarian                                       ║");
        System.out.println("║  3. Register New Member                                      ║");
        System.out.println("║  4. Browse Books (Guest)                                     ║");
        System.out.println("║  0. Exit                                                     ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: loginAsMember(); break;
            case 2: loginAsLibrarian(); break;
            case 3: registerNewMember(); break;
            case 4: browseBooks(); break;
            case 0: exitApplication(); break;
            default: System.out.println("Invalid option. Please try again.");
        }
    }

    private static void showLibrarianMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                   LIBRARIAN DASHBOARD                        ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  BOOK MANAGEMENT                                             ║");
        System.out.println("║  1.  View All Books                                          ║");
        System.out.println("║  2.  Add New Book                                            ║");
        System.out.println("║  3.  Search Books                                            ║");
        System.out.println("║  4.  View Book Details                                       ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  MEMBER MANAGEMENT                                           ║");
        System.out.println("║  5.  View All Members                                        ║");
        System.out.println("║  6.  View Member Details                                     ║");
        System.out.println("║  7.  Members with Overdue Books                              ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  TRANSACTIONS                                                ║");
        System.out.println("║  8.  Process Book Borrow                                     ║");
        System.out.println("║  9.  Process Book Return                                     ║");
        System.out.println("║  10. View Overdue Records                                    ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  FINES & REPORTS                                             ║");
        System.out.println("║  11. View Unpaid Fines                                       ║");
        System.out.println("║  12. Process Fine Payment                                    ║");
        System.out.println("║  13. Waive Fine                                              ║");
        System.out.println("║  14. View Statistics                                         ║");
        System.out.println("║  15. Books by Category                                       ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  0.  Logout                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: viewAllBooks(); break;
            case 2: addNewBook(); break;
            case 3: searchBooks(); break;
            case 4: viewBookDetails(); break;
            case 5: viewAllMembers(); break;
            case 6: viewMemberDetails(); break;
            case 7: viewMembersWithOverdue(); break;
            case 8: processBookBorrow(); break;
            case 9: processBookReturn(); break;
            case 10: viewOverdueRecords(); break;
            case 11: viewUnpaidFines(); break;
            case 12: processFinePayment(); break;
            case 13: waiveFine(); break;
            case 14: viewStatistics(); break;
            case 15: viewBooksByCategory(); break;
            case 0: logout(); break;
            default: System.out.println("Invalid option.");
        }
    }

    private static void showMemberMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                     MEMBER DASHBOARD                         ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  BOOKS                                                       ║");
        System.out.println("║  1.  Browse All Books                                        ║");
        System.out.println("║  2.  Search Books                                            ║");
        System.out.println("║  3.  View Available Books                                    ║");
        System.out.println("║  4.  View Book Details                                       ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  MY ACCOUNT                                                  ║");
        System.out.println("║  5.  Borrow a Book                                           ║");
        System.out.println("║  6.  Return a Book                                           ║");
        System.out.println("║  7.  My Borrowed Books                                       ║");
        System.out.println("║  8.  My Borrow History                                       ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  RESERVATIONS                                                ║");
        System.out.println("║  9.  Reserve a Book                                          ║");
        System.out.println("║  10. My Reservations                                         ║");
        System.out.println("║  11. Cancel Reservation                                      ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  FINES                                                       ║");
        System.out.println("║  12. View My Fines                                           ║");
        System.out.println("║  13. Pay Fine                                                ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  14. My Profile                                              ║");
        System.out.println("║  0.  Logout                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: viewAllBooks(); break;
            case 2: searchBooks(); break;
            case 3: viewAvailableBooks(); break;
            case 4: viewBookDetails(); break;
            case 5: borrowBook(); break;
            case 6: returnBook(); break;
            case 7: viewMyBorrowedBooks(); break;
            case 8: viewMyBorrowHistory(); break;
            case 9: reserveBook(); break;
            case 10: viewMyReservations(); break;
            case 11: cancelReservation(); break;
            case 12: viewMyFines(); break;
            case 13: payMyFine(); break;
            case 14: viewMyProfile(); break;
            case 0: logout(); break;
            default: System.out.println("Invalid option.");
        }
    }

    // ==================== Authentication Methods ====================
    
    private static void loginAsMember() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        try {
            Member member = library.getMember(memberId);
            currentUserId = memberId;
            isLibrarian = false;
            member.updateLastLogin();
            System.out.println("\n✓ Welcome, " + member.getName() + "!");
            if (!member.isMembershipValid()) {
                System.out.println("⚠ Your membership has expired. Please renew.");
            }
            if (member.hasOutstandingFines()) {
                System.out.println("⚠ You have outstanding fines: $" + 
                        String.format("%.2f", member.getOutstandingFines()));
            }
        } catch (MemberNotFoundException e) {
            System.out.println("⚠ Member not found. Please check your ID or register.");
        }
    }

    private static void loginAsLibrarian() {
        System.out.print("Enter Librarian ID: ");
        String libId = scanner.nextLine();
        // Simplified auth - in production, would verify credentials
        if (libId.startsWith("LIB")) {
            currentUserId = libId;
            isLibrarian = true;
            System.out.println("\n✓ Welcome, Librarian!");
        } else {
            System.out.println("⚠ Invalid librarian ID.");
        }
    }

    private static void registerNewMember() {
        System.out.println("\n--- New Member Registration ---");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        System.out.println("\nMembership Types:");
        System.out.println("1. Basic (3 books, 14 days)");
        System.out.println("2. Standard (5 books, 21 days)");
        System.out.println("3. Premium (10 books, 30 days)");
        System.out.println("4. Student (7 books, 28 days)");
        System.out.print("Choose membership type: ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine();
        
        Member.MembershipType type;
        switch (typeChoice) {
            case 2: type = Member.MembershipType.STANDARD; break;
            case 3: type = Member.MembershipType.PREMIUM; break;
            case 4: type = Member.MembershipType.STUDENT; break;
            default: type = Member.MembershipType.BASIC;
        }
        
        Member member = new Member(userId, name, email, phone, type);
        library.registerMember(member);
        System.out.println("\n✓ Registration successful! You can now login.");
    }

    private static void logout() {
        System.out.println("Goodbye!");
        currentUserId = null;
        isLibrarian = false;
    }

    private static void exitApplication() {
        System.out.println("\nThank you for using the Library Management System!");
        System.out.println("Goodbye! 📚");
        System.exit(0);
    }

    // ==================== Book Operations ====================
    
    private static void browseBooks() {
        viewAllBooks();
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private static void viewAllBooks() {
        System.out.println("\n═══════════════════════ ALL BOOKS ═══════════════════════");
        List<Book> books = library.viewAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            books.forEach(System.out::println);
        }
        System.out.println("═════════════════════════════════════════════════════════");
        System.out.println("Total: " + books.size() + " books");
    }

    private static void viewAvailableBooks() {
        System.out.println("\n═════════════════════ AVAILABLE BOOKS ═════════════════════");
        List<Book> books = library.getAvailableBooks();
        if (books.isEmpty()) {
            System.out.println("No books currently available.");
        } else {
            books.forEach(System.out::println);
        }
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println("Total available: " + books.size() + " books");
    }

    private static void searchBooks() {
        System.out.println("\n--- Search Books ---");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Author");
        System.out.println("3. Search by Category");
        System.out.println("4. General Search");
        System.out.print("Choose search type: ");
        int searchType = scanner.nextInt();
        scanner.nextLine();
        
        List<Book> results = new java.util.ArrayList<>();
        switch (searchType) {
            case 1: {
                System.out.print("Enter title: ");
                String title = scanner.nextLine();
                results = library.searchByTitle(title);
                break;
            }
            case 2: {
                System.out.print("Enter author: ");
                String author = scanner.nextLine();
                results = library.searchByAuthor(author);
                break;
            }
            case 3: {
                System.out.println("\nCategories:");
                for (BookCategory cat : BookCategory.values()) {
                    System.out.println("  " + cat.getCode() + " - " + cat.getDisplayName());
                }
                System.out.print("Enter category code: ");
                String code = scanner.nextLine();
                BookCategory category = BookCategory.fromCode(code);
                results = library.searchByCategory(category);
                break;
            }
            default: {
                System.out.print("Enter search term: ");
                String query = scanner.nextLine();
                results = library.advancedSearch(query);
            }
        }
        
        System.out.println("\n═══════════════════ SEARCH RESULTS ═══════════════════");
        if (results.isEmpty()) {
            System.out.println("No books found matching your search.");
        } else {
            results.forEach(System.out::println);
        }
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("Found: " + results.size() + " books");
    }

    private static void viewBookDetails() {
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();
        Book book = library.getBook(bookId);
        System.out.println(book.toDetailedString());
    }

    private static void addNewBook() {
        System.out.println("\n--- Add New Book ---");
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter ISBN (optional, press Enter to skip): ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter Publisher (optional): ");
        String publisher = scanner.nextLine();
        System.out.print("Enter Publication Year: ");
        int year = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("\nCategories:");
        for (BookCategory cat : BookCategory.values()) {
            System.out.println("  " + cat.getCode() + " - " + cat.getDisplayName());
        }
        System.out.print("Enter category code: ");
        String catCode = scanner.nextLine();
        BookCategory category = BookCategory.fromCode(catCode);
        
        System.out.print("Enter number of copies: ");
        int copies = scanner.nextInt();
        scanner.nextLine();
        
        Book book = new Book.Builder(id, title, author)
                .isbn(isbn.isEmpty() ? null : isbn)
                .publisher(publisher.isEmpty() ? null : publisher)
                .publicationYear(year)
                .category(category)
                .totalCopies(copies)
                .build();
        
        library.addBook(book);
    }

    // ==================== Borrow/Return Operations ====================
    
    private static void borrowBook() {
        System.out.print("Enter Book ID to borrow: ");
        String bookId = scanner.nextLine();
        library.borrowBook(bookId, currentUserId);
    }

    private static void returnBook() {
        viewMyBorrowedBooks();
        System.out.print("\nEnter Book ID to return: ");
        String bookId = scanner.nextLine();
        library.returnBook(bookId, currentUserId);
    }

    private static void processBookBorrow() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();
        library.borrowBook(bookId, memberId);
    }

    private static void processBookReturn() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();
        library.returnBook(bookId, memberId);
    }

    private static void viewMyBorrowedBooks() {
        System.out.println("\n═══════════════════ MY BORROWED BOOKS ═══════════════════");
        List<BorrowRecord> records = library.getActiveBorrows(currentUserId);
        if (records.isEmpty()) {
            System.out.println("You have no borrowed books.");
        } else {
            for (BorrowRecord record : records) {
                Book book = library.getBook(record.getBookId());
                System.out.println("  " + book.getTitle() + " (ID: " + book.getId() + ")");
                System.out.println("    Due: " + record.getDueDate().toLocalDate() + 
                        (record.isOverdue() ? " [OVERDUE]" : " (" + record.getDaysRemaining() + " days left)"));
            }
        }
        System.out.println("══════════════════════════════════════════════════════════");
    }

    private static void viewMyBorrowHistory() {
        System.out.println("\n═══════════════════ MY BORROW HISTORY ═══════════════════");
        List<BorrowRecord> records = library.getBorrowHistory(currentUserId);
        if (records.isEmpty()) {
            System.out.println("No borrow history.");
        } else {
            records.forEach(System.out::println);
        }
        System.out.println("══════════════════════════════════════════════════════════");
    }

    private static void viewOverdueRecords() {
        System.out.println("\n═══════════════════ OVERDUE RECORDS ═══════════════════");
        List<BorrowRecord> records = library.getAllOverdueRecords();
        if (records.isEmpty()) {
            System.out.println("No overdue records.");
        } else {
            records.forEach(System.out::println);
        }
        System.out.println("════════════════════════════════════════════════════════");
    }

    // ==================== Reservation Operations ====================
    
    private static void reserveBook() {
        System.out.print("Enter Book ID to reserve: ");
        String bookId = scanner.nextLine();
        library.reserveBook(bookId, currentUserId);
    }

    private static void viewMyReservations() {
        System.out.println("\n═══════════════════ MY RESERVATIONS ═══════════════════");
        List<Reservation> reservations = library.getMemberReservations(currentUserId);
        if (reservations.isEmpty()) {
            System.out.println("You have no reservations.");
        } else {
            reservations.forEach(System.out::println);
        }
        System.out.println("════════════════════════════════════════════════════════");
    }

    private static void cancelReservation() {
        viewMyReservations();
        System.out.print("\nEnter Reservation ID to cancel: ");
        String reservationId = scanner.nextLine();
        library.cancelReservation(reservationId);
    }

    // ==================== Fine Operations ====================
    
    private static void viewMyFines() {
        System.out.println("\n═══════════════════════ MY FINES ═══════════════════════");
        List<Fine> fines = library.getMemberFines(currentUserId);
        if (fines.isEmpty()) {
            System.out.println("You have no fines.");
        } else {
            fines.forEach(System.out::println);
            double total = library.getTotalUnpaidFines(currentUserId);
            if (total > 0) {
                System.out.println("\nTotal Outstanding: $" + String.format("%.2f", total));
            }
        }
        System.out.println("═════════════════════════════════════════════════════════");
    }

    private static void payMyFine() {
        viewMyFines();
        System.out.print("\nEnter Fine ID to pay: ");
        String fineId = scanner.nextLine();
        System.out.print("Enter payment amount: $");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        library.payFine(fineId, amount);
    }

    private static void viewUnpaidFines() {
        System.out.println("\n═══════════════════ UNPAID FINES ═══════════════════");
        List<Fine> fines = library.getUnpaidFines();
        if (fines.isEmpty()) {
            System.out.println("No unpaid fines.");
        } else {
            fines.forEach(System.out::println);
        }
        System.out.println("═════════════════════════════════════════════════════");
    }

    private static void processFinePayment() {
        System.out.print("Enter Fine ID: ");
        String fineId = scanner.nextLine();
        System.out.print("Enter payment amount: $");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        library.payFine(fineId, amount);
    }

    private static void waiveFine() {
        System.out.print("Enter Fine ID: ");
        String fineId = scanner.nextLine();
        System.out.print("Enter reason for waiver: ");
        String reason = scanner.nextLine();
        library.waiveFine(fineId, reason);
    }

    // ==================== Member Operations ====================
    
    private static void viewAllMembers() {
        System.out.println("\n═══════════════════════ ALL MEMBERS ═══════════════════════");
        List<Member> members = library.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered.");
        } else {
            members.forEach(System.out::println);
        }
        System.out.println("════════════════════════════════════════════════════════════");
    }

    private static void viewMemberDetails() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        Member member = library.getMember(memberId);
        System.out.println(member.toDetailedString());
    }

    private static void viewMembersWithOverdue() {
        System.out.println("\n═════════════════ MEMBERS WITH OVERDUE BOOKS ═════════════════");
        List<Member> members = library.getMembersWithOverdueBooks();
        if (members.isEmpty()) {
            System.out.println("No members have overdue books.");
        } else {
            members.forEach(System.out::println);
        }
        System.out.println("═══════════════════════════════════════════════════════════════");
    }

    private static void viewMyProfile() {
        Member member = library.getMember(currentUserId);
        System.out.println(member.toDetailedString());
    }

    // ==================== Statistics ====================
    
    private static void viewStatistics() {
        System.out.println(library.getStatistics());
    }

    private static void viewBooksByCategory() {
        System.out.println("\n═══════════════════ BOOKS BY CATEGORY ═══════════════════");
        library.getBooksByCategory().forEach((category, count) -> 
                System.out.println("  " + category.getDisplayName() + ": " + count + " books"));
        System.out.println("══════════════════════════════════════════════════════════");
    }

    // ==================== Sample Data ====================
    
    private static void initializeSampleData() {
        // Add sample books
        library.addBook(new Book.Builder("101", "The Great Gatsby", "F. Scott Fitzgerald")
                .isbn("978-0743273565")
                .publisher("Scribner")
                .publicationYear(1925)
                .category(BookCategory.FICTION)
                .totalCopies(3)
                .build());
        
        library.addBook(new Book.Builder("102", "Clean Code", "Robert C. Martin")
                .isbn("978-0132350884")
                .publisher("Prentice Hall")
                .publicationYear(2008)
                .category(BookCategory.TECHNOLOGY)
                .totalCopies(2)
                .build());
        
        library.addBook(new Book.Builder("103", "A Brief History of Time", "Stephen Hawking")
                .isbn("978-0553380163")
                .publisher("Bantam")
                .publicationYear(1988)
                .category(BookCategory.SCIENCE)
                .totalCopies(2)
                .build());
        
        library.addBook(new Book.Builder("104", "1984", "George Orwell")
                .isbn("978-0451524935")
                .publisher("Signet Classic")
                .publicationYear(1949)
                .category(BookCategory.FICTION)
                .totalCopies(4)
                .build());
        
        library.addBook(new Book.Builder("105", "The Art of War", "Sun Tzu")
                .isbn("978-1590302255")
                .publisher("Shambhala")
                .publicationYear(-500)
                .category(BookCategory.HISTORY)
                .totalCopies(2)
                .build());

        library.addBook(new Book.Builder("106", "Design Patterns", "Gang of Four")
                .isbn("978-0201633610")
                .publisher("Addison-Wesley")
                .publicationYear(1994)
                .category(BookCategory.TECHNOLOGY)
                .totalCopies(2)
                .build());
        
        // Add sample members
        library.registerMember(new Member("M001", "Alice Johnson", "alice@email.com", 
                "555-0101", Member.MembershipType.PREMIUM));
        library.registerMember(new Member("M002", "Bob Smith", "bob@email.com", 
                "555-0102", Member.MembershipType.STANDARD));
        library.registerMember(new Member("M003", "Carol White", "carol@email.com", 
                "555-0103", Member.MembershipType.STUDENT));
        
        System.out.println("\n✓ Sample data initialized successfully!");
    }
}
