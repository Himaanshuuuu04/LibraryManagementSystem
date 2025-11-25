// File: ILibraryService.java
import java.util.List;
import java.util.Map;

/**
 * Interface defining the core library management operations.
 * Provides comprehensive book, member, and transaction management.
 */
public interface ILibraryService {
    
    // ==================== Book Management ====================
    void addBook(Book book);
    void updateBook(Book book);
    void removeBook(String bookId);
    Book getBook(String bookId);
    List<Book> viewAllBooks();
    List<Book> getAvailableBooks();
    
    // ==================== Search Operations ====================
    List<Book> searchByTitle(String title);
    List<Book> searchByAuthor(String author);
    List<Book> searchByCategory(BookCategory category);
    List<Book> searchByIsbn(String isbn);
    List<Book> advancedSearch(String query);
    
    // ==================== Member Management ====================
    void registerMember(Member member);
    void updateMember(Member member);
    void deactivateMember(String memberId);
    Member getMember(String memberId);
    List<Member> getAllMembers();
    List<Member> getActiveMembers();
    List<Member> getMembersWithOverdueBooks();
    
    // ==================== Borrow/Return Operations ====================
    BorrowRecord borrowBook(String bookId, String memberId);
    BorrowRecord returnBook(String bookId, String memberId);
    List<BorrowRecord> getBorrowHistory(String memberId);
    List<BorrowRecord> getActiveBorrows(String memberId);
    List<BorrowRecord> getAllOverdueRecords();
    List<BorrowRecord> getBookBorrowHistory(String bookId);
    
    // ==================== Reservation Operations ====================
    Reservation reserveBook(String bookId, String memberId);
    void cancelReservation(String reservationId);
    List<Reservation> getMemberReservations(String memberId);
    List<Reservation> getBookReservations(String bookId);
    void processReservationQueue(String bookId);
    
    // ==================== Fine Management ====================
    Fine issueFine(String memberId, String bookId, Fine.FineType fineType, double amount);
    void payFine(String fineId, double amount);
    void waiveFine(String fineId, String reason);
    List<Fine> getMemberFines(String memberId);
    List<Fine> getUnpaidFines();
    double getTotalUnpaidFines(String memberId);
    
    // ==================== Statistics & Reports ====================
    LibraryStatistics getStatistics();
    Map<BookCategory, Integer> getBooksByCategory();
    List<Book> getMostBorrowedBooks(int limit);
    List<Member> getMostActiveMembers(int limit);
}

/**
 * Data class holding library statistics.
 */
class LibraryStatistics {
    private int totalBooks;
    private int availableBooks;
    private int borrowedBooks;
    private int totalMembers;
    private int activeMembers;
    private int totalBorrowRecords;
    private int overdueRecords;
    private int activeReservations;
    private double totalUnpaidFines;
    private double totalCollectedFines;

    public LibraryStatistics() {}

    // Getters and Setters
    public int getTotalBooks() { return totalBooks; }
    public void setTotalBooks(int totalBooks) { this.totalBooks = totalBooks; }
    
    public int getAvailableBooks() { return availableBooks; }
    public void setAvailableBooks(int availableBooks) { this.availableBooks = availableBooks; }
    
    public int getBorrowedBooks() { return borrowedBooks; }
    public void setBorrowedBooks(int borrowedBooks) { this.borrowedBooks = borrowedBooks; }
    
    public int getTotalMembers() { return totalMembers; }
    public void setTotalMembers(int totalMembers) { this.totalMembers = totalMembers; }
    
    public int getActiveMembers() { return activeMembers; }
    public void setActiveMembers(int activeMembers) { this.activeMembers = activeMembers; }
    
    public int getTotalBorrowRecords() { return totalBorrowRecords; }
    public void setTotalBorrowRecords(int totalBorrowRecords) { this.totalBorrowRecords = totalBorrowRecords; }
    
    public int getOverdueRecords() { return overdueRecords; }
    public void setOverdueRecords(int overdueRecords) { this.overdueRecords = overdueRecords; }
    
    public int getActiveReservations() { return activeReservations; }
    public void setActiveReservations(int activeReservations) { this.activeReservations = activeReservations; }
    
    public double getTotalUnpaidFines() { return totalUnpaidFines; }
    public void setTotalUnpaidFines(double totalUnpaidFines) { this.totalUnpaidFines = totalUnpaidFines; }
    
    public double getTotalCollectedFines() { return totalCollectedFines; }
    public void setTotalCollectedFines(double totalCollectedFines) { this.totalCollectedFines = totalCollectedFines; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════╗\n");
        sb.append(String.format("║ %-60s ║%n", "LIBRARY STATISTICS"));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Total Books:          %-38d ║%n", totalBooks));
        sb.append(String.format("║ Available Books:      %-38d ║%n", availableBooks));
        sb.append(String.format("║ Currently Borrowed:   %-38d ║%n", borrowedBooks));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Total Members:        %-38d ║%n", totalMembers));
        sb.append(String.format("║ Active Members:       %-38d ║%n", activeMembers));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Total Borrow Records: %-38d ║%n", totalBorrowRecords));
        sb.append(String.format("║ Overdue Records:      %-38d ║%n", overdueRecords));
        sb.append(String.format("║ Active Reservations:  %-38d ║%n", activeReservations));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Unpaid Fines:         $%-37.2f ║%n", totalUnpaidFines));
        sb.append(String.format("║ Collected Fines:      $%-37.2f ║%n", totalCollectedFines));
        sb.append("╚══════════════════════════════════════════════════════════════╝");
        return sb.toString();
    }
}
