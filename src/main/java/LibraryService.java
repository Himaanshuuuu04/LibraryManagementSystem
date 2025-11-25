// File: LibraryService.java
import java.util.*;
import java.util.stream.Collectors;

/**
 * Implementation of the library service providing comprehensive book,
 * member, and transaction management functionality.
 */
public class LibraryService implements ILibraryService {
    private final Map<String, Book> books;
    private final Map<String, Member> members;
    private final List<BorrowRecord> borrowRecords;
    private final List<Reservation> reservations;
    private final List<Fine> fines;
    private final Map<String, Integer> bookBorrowCounts;

    public LibraryService() {
        this.books = new HashMap<>();
        this.members = new HashMap<>();
        this.borrowRecords = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.fines = new ArrayList<>();
        this.bookBorrowCounts = new HashMap<>();
    }

    // ==================== Book Management ====================
    
    @Override
    public void addBook(Book book) {
        if (book == null || book.getId() == null) {
            throw new ValidationException("Book and book ID cannot be null");
        }
        if (books.containsKey(book.getId())) {
            throw new DuplicateEntryException("Book", book.getId());
        }
        books.put(book.getId(), book);
        bookBorrowCounts.put(book.getId(), 0);
        System.out.println("✓ Book added: " + book.getTitle());
    }

    @Override
    public void updateBook(Book book) {
        if (!books.containsKey(book.getId())) {
            throw new BookNotFoundException(book.getId());
        }
        books.put(book.getId(), book);
        System.out.println("✓ Book updated: " + book.getTitle());
    }

    @Override
    public void removeBook(String bookId) {
        Book book = getBook(bookId);
        if (!book.isAvailable()) {
            throw new InvalidOperationException("Cannot remove book that is currently borrowed");
        }
        books.remove(bookId);
        System.out.println("✓ Book removed: " + book.getTitle());
    }

    @Override
    public Book getBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            throw new BookNotFoundException(bookId);
        }
        return book;
    }

    @Override
    public List<Book> viewAllBooks() {
        return new ArrayList<>(books.values());
    }

    @Override
    public List<Book> getAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    // ==================== Search Operations ====================
    
    @Override
    public List<Book> searchByTitle(String title) {
        String searchTerm = title.toLowerCase();
        return books.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> searchByAuthor(String author) {
        String searchTerm = author.toLowerCase();
        return books.values().stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> searchByCategory(BookCategory category) {
        return books.values().stream()
                .filter(b -> b.getCategory() == category)
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> searchByIsbn(String isbn) {
        return books.values().stream()
                .filter(b -> isbn.equals(b.getIsbn()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> advancedSearch(String query) {
        String searchTerm = query.toLowerCase();
        return books.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(searchTerm) ||
                        b.getAuthor().toLowerCase().contains(searchTerm) ||
                        (b.getIsbn() != null && b.getIsbn().contains(searchTerm)) ||
                        b.getCategory().getDisplayName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    // ==================== Member Management ====================
    
    @Override
    public void registerMember(Member member) {
        if (member == null || member.getUserId() == null) {
            throw new ValidationException("Member and member ID cannot be null");
        }
        if (members.containsKey(member.getUserId())) {
            throw new DuplicateEntryException("Member", member.getUserId());
        }
        members.put(member.getUserId(), member);
        System.out.println("✓ Member registered: " + member.getName());
    }

    @Override
    public void updateMember(Member member) {
        if (!members.containsKey(member.getUserId())) {
            throw new MemberNotFoundException(member.getUserId());
        }
        members.put(member.getUserId(), member);
        System.out.println("✓ Member updated: " + member.getName());
    }

    @Override
    public void deactivateMember(String memberId) {
        Member member = getMember(memberId);
        if (!member.getCurrentBorrowedBookIds().isEmpty()) {
            throw new InvalidOperationException("Cannot deactivate member with borrowed books");
        }
        member.deactivate();
        System.out.println("✓ Member deactivated: " + member.getName());
    }

    @Override
    public Member getMember(String memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }
        return member;
    }

    @Override
    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    @Override
    public List<Member> getActiveMembers() {
        return members.values().stream()
                .filter(Member::isActive)
                .filter(Member::isMembershipValid)
                .collect(Collectors.toList());
    }

    @Override
    public List<Member> getMembersWithOverdueBooks() {
        Set<String> membersWithOverdue = borrowRecords.stream()
                .filter(r -> !r.isReturned() && r.isOverdue())
                .map(BorrowRecord::getMemberId)
                .collect(Collectors.toSet());
        
        return members.values().stream()
                .filter(m -> membersWithOverdue.contains(m.getUserId()))
                .collect(Collectors.toList());
    }

    // ==================== Borrow/Return Operations ====================
    
    @Override
    public BorrowRecord borrowBook(String bookId, String memberId) {
        Book book = getBook(bookId);
        Member member = getMember(memberId);
        
        // Validations
        if (!member.isActive()) {
            throw new InvalidOperationException("Member account is not active");
        }
        if (!member.isMembershipValid()) {
            throw new InvalidOperationException("Membership has expired. Please renew.");
        }
        if (!member.canBorrowMore()) {
            throw new BorrowLimitExceededException(memberId, member.getMaxBorrowLimit());
        }
        if (member.hasOutstandingFines() && member.getOutstandingFines() >= 10.0) {
            throw new UnpaidFinesException(memberId, member.getOutstandingFines());
        }
        if (!book.isAvailable()) {
            throw new BookNotAvailableException(bookId, "All copies are currently borrowed");
        }
        if (member.hasBorrowedBook(bookId)) {
            throw new InvalidOperationException("Member already has a copy of this book");
        }
        
        // Process borrow
        book.borrowCopy();
        member.borrowBook(bookId);
        
        BorrowRecord record = new BorrowRecord(bookId, memberId, member.getBorrowDays());
        borrowRecords.add(record);
        bookBorrowCounts.merge(bookId, 1, Integer::sum);
        
        System.out.println("✓ Book borrowed successfully!");
        System.out.println("  Book: " + book.getTitle());
        System.out.println("  Member: " + member.getName());
        System.out.println("  Due Date: " + record.getDueDate().toLocalDate());
        
        // Check and fulfill any pending reservations from this member
        cancelMemberReservationForBook(memberId, bookId);
        
        return record;
    }

    @Override
    public BorrowRecord returnBook(String bookId, String memberId) {
        Book book = getBook(bookId);
        Member member = getMember(memberId);
        
        if (!member.hasBorrowedBook(bookId)) {
            throw new InvalidOperationException("This member has not borrowed this book");
        }
        
        // Find the active borrow record
        BorrowRecord record = borrowRecords.stream()
                .filter(r -> r.getBookId().equals(bookId) && 
                        r.getMemberId().equals(memberId) && 
                        !r.isReturned())
                .findFirst()
                .orElseThrow(() -> new InvalidOperationException("No active borrow record found"));
        
        // Process return
        record.markReturned();
        book.returnCopy();
        member.returnBook(bookId);
        
        System.out.println("✓ Book returned successfully!");
        System.out.println("  Book: " + book.getTitle());
        System.out.println("  Member: " + member.getName());
        
        // Handle overdue fine
        if (record.getFineAmount() > 0) {
            Fine fine = issueFine(memberId, bookId, Fine.FineType.OVERDUE, record.getFineAmount());
            System.out.println("⚠ Overdue fine issued: $" + String.format("%.2f", fine.getAmount()));
        }
        
        // Process reservation queue
        processReservationQueue(bookId);
        
        return record;
    }

    @Override
    public List<BorrowRecord> getBorrowHistory(String memberId) {
        getMember(memberId); // Validate member exists
        return borrowRecords.stream()
                .filter(r -> r.getMemberId().equals(memberId))
                .sorted(Comparator.comparing(BorrowRecord::getBorrowDate).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public List<BorrowRecord> getActiveBorrows(String memberId) {
        getMember(memberId); // Validate member exists
        return borrowRecords.stream()
                .filter(r -> r.getMemberId().equals(memberId) && !r.isReturned())
                .collect(Collectors.toList());
    }

    @Override
    public List<BorrowRecord> getAllOverdueRecords() {
        return borrowRecords.stream()
                .filter(r -> !r.isReturned() && r.isOverdue())
                .collect(Collectors.toList());
    }

    @Override
    public List<BorrowRecord> getBookBorrowHistory(String bookId) {
        getBook(bookId); // Validate book exists
        return borrowRecords.stream()
                .filter(r -> r.getBookId().equals(bookId))
                .sorted(Comparator.comparing(BorrowRecord::getBorrowDate).reversed())
                .collect(Collectors.toList());
    }

    // ==================== Reservation Operations ====================
    
    @Override
    public Reservation reserveBook(String bookId, String memberId) {
        Book book = getBook(bookId);
        Member member = getMember(memberId);
        
        if (!member.isActive() || !member.isMembershipValid()) {
            throw new InvalidOperationException("Member account is not active or membership expired");
        }
        
        if (book.isAvailable()) {
            throw new InvalidOperationException("Book is available. Please borrow it directly.");
        }
        
        // Check if already reserved by this member
        boolean alreadyReserved = reservations.stream()
                .anyMatch(r -> r.getBookId().equals(bookId) && 
                        r.getMemberId().equals(memberId) && 
                        r.isActive());
        
        if (alreadyReserved) {
            throw new InvalidOperationException("You already have an active reservation for this book");
        }
        
        Reservation reservation = new Reservation(bookId, memberId);
        reservations.add(reservation);
        
        // Set queue position
        long queuePosition = reservations.stream()
                .filter(r -> r.getBookId().equals(bookId) && r.isActive())
                .count();
        reservation.setQueuePosition((int) queuePosition);
        
        System.out.println("✓ Reservation created successfully!");
        System.out.println("  Book: " + book.getTitle());
        System.out.println("  Queue Position: " + reservation.getQueuePosition());
        
        return reservation;
    }

    @Override
    public void cancelReservation(String reservationId) {
        Reservation reservation = reservations.stream()
                .filter(r -> r.getReservationId().equals(reservationId))
                .findFirst()
                .orElseThrow(() -> new InvalidOperationException("Reservation not found: " + reservationId));
        
        reservation.cancel();
        updateReservationQueue(reservation.getBookId());
        System.out.println("✓ Reservation cancelled");
    }

    @Override
    public List<Reservation> getMemberReservations(String memberId) {
        getMember(memberId);
        return reservations.stream()
                .filter(r -> r.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Reservation> getBookReservations(String bookId) {
        getBook(bookId);
        return reservations.stream()
                .filter(r -> r.getBookId().equals(bookId) && r.isActive())
                .sorted(Comparator.comparing(Reservation::getQueuePosition))
                .collect(Collectors.toList());
    }

    @Override
    public void processReservationQueue(String bookId) {
        Book book = books.get(bookId);
        if (book == null || !book.isAvailable()) return;
        
        // Find first pending reservation
        Optional<Reservation> nextReservation = reservations.stream()
                .filter(r -> r.getBookId().equals(bookId) && 
                        r.getStatus() == Reservation.Status.PENDING)
                .min(Comparator.comparing(Reservation::getQueuePosition));
        
        if (nextReservation.isPresent()) {
            Reservation reservation = nextReservation.get();
            reservation.fulfill();
            System.out.println("📧 Notification: Book '" + book.getTitle() + 
                    "' is now available for member " + reservation.getMemberId());
            updateReservationQueue(bookId);
        }
    }

    private void updateReservationQueue(String bookId) {
        List<Reservation> activeReservations = reservations.stream()
                .filter(r -> r.getBookId().equals(bookId) && 
                        r.getStatus() == Reservation.Status.PENDING)
                .sorted(Comparator.comparing(Reservation::getReservationDate))
                .collect(Collectors.toList());
        
        for (int i = 0; i < activeReservations.size(); i++) {
            activeReservations.get(i).setQueuePosition(i + 1);
        }
    }

    private void cancelMemberReservationForBook(String memberId, String bookId) {
        reservations.stream()
                .filter(r -> r.getBookId().equals(bookId) && 
                        r.getMemberId().equals(memberId) && 
                        r.isActive())
                .forEach(Reservation::cancel);
    }

    // ==================== Fine Management ====================
    
    @Override
    public Fine issueFine(String memberId, String bookId, Fine.FineType fineType, double amount) {
        getMember(memberId);
        getBook(bookId);
        
        Fine fine = new Fine(memberId, bookId, fineType, amount);
        fines.add(fine);
        
        Member member = members.get(memberId);
        member.addFine(amount);
        
        return fine;
    }

    @Override
    public void payFine(String fineId, double amount) {
        Fine fine = fines.stream()
                .filter(f -> f.getFineId().equals(fineId))
                .findFirst()
                .orElseThrow(() -> new InvalidOperationException("Fine not found: " + fineId));
        
        if (fine.isPaid()) {
            throw new InvalidOperationException("Fine is already paid");
        }
        
        fine.pay(amount);
        Member member = members.get(fine.getMemberId());
        member.payFine(amount);
        
        System.out.println("✓ Payment processed: $" + String.format("%.2f", amount));
        if (fine.getRemainingAmount() > 0) {
            System.out.println("  Remaining: $" + String.format("%.2f", fine.getRemainingAmount()));
        }
    }

    @Override
    public void waiveFine(String fineId, String reason) {
        Fine fine = fines.stream()
                .filter(f -> f.getFineId().equals(fineId))
                .findFirst()
                .orElseThrow(() -> new InvalidOperationException("Fine not found: " + fineId));
        
        double waivedAmount = fine.getRemainingAmount();
        fine.waive(reason);
        
        Member member = members.get(fine.getMemberId());
        member.payFine(waivedAmount); // Mark as resolved
        
        System.out.println("✓ Fine waived: $" + String.format("%.2f", waivedAmount));
    }

    @Override
    public List<Fine> getMemberFines(String memberId) {
        getMember(memberId);
        return fines.stream()
                .filter(f -> f.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Fine> getUnpaidFines() {
        return fines.stream()
                .filter(f -> !f.isPaid())
                .collect(Collectors.toList());
    }

    @Override
    public double getTotalUnpaidFines(String memberId) {
        return fines.stream()
                .filter(f -> f.getMemberId().equals(memberId) && !f.isPaid())
                .mapToDouble(Fine::getRemainingAmount)
                .sum();
    }

    // ==================== Statistics & Reports ====================
    
    @Override
    public LibraryStatistics getStatistics() {
        LibraryStatistics stats = new LibraryStatistics();
        
        int totalCopies = books.values().stream().mapToInt(Book::getTotalCopies).sum();
        int availableCopies = books.values().stream().mapToInt(Book::getAvailableCopies).sum();
        
        stats.setTotalBooks(totalCopies);
        stats.setAvailableBooks(availableCopies);
        stats.setBorrowedBooks(totalCopies - availableCopies);
        stats.setTotalMembers(members.size());
        stats.setActiveMembers((int) members.values().stream()
                .filter(m -> m.isActive() && m.isMembershipValid()).count());
        stats.setTotalBorrowRecords(borrowRecords.size());
        stats.setOverdueRecords((int) borrowRecords.stream()
                .filter(r -> !r.isReturned() && r.isOverdue()).count());
        stats.setActiveReservations((int) reservations.stream()
                .filter(Reservation::isActive).count());
        stats.setTotalUnpaidFines(fines.stream()
                .filter(f -> !f.isPaid())
                .mapToDouble(Fine::getRemainingAmount).sum());
        stats.setTotalCollectedFines(fines.stream()
                .mapToDouble(Fine::getPaidAmount).sum());
        
        return stats;
    }

    @Override
    public Map<BookCategory, Integer> getBooksByCategory() {
        return books.values().stream()
                .collect(Collectors.groupingBy(
                        Book::getCategory,
                        Collectors.summingInt(Book::getTotalCopies)));
    }

    @Override
    public List<Book> getMostBorrowedBooks(int limit) {
        return bookBorrowCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limit)
                .map(e -> books.get(e.getKey()))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public List<Member> getMostActiveMembers(int limit) {
        return members.values().stream()
                .sorted(Comparator.comparing(Member::getTotalBooksBorrowed).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }
}
