// File: BorrowRecord.java
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Represents a borrow transaction in the library system.
 * Tracks when a book was borrowed, when it's due, and when it was returned.
 */
public class BorrowRecord {
    private static int idCounter = 1;
    
    private final String recordId;
    private final String bookId;
    private final String memberId;
    private final LocalDateTime borrowDate;
    private final LocalDateTime dueDate;
    private LocalDateTime returnDate;
    private boolean isReturned;
    private double fineAmount;

    public static final int DEFAULT_BORROW_DAYS = 14;
    public static final double FINE_PER_DAY = 0.50;

    public BorrowRecord(String bookId, String memberId) {
        this.recordId = "BR" + String.format("%05d", idCounter++);
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = LocalDateTime.now();
        this.dueDate = borrowDate.plusDays(DEFAULT_BORROW_DAYS);
        this.isReturned = false;
        this.fineAmount = 0.0;
    }

    public BorrowRecord(String bookId, String memberId, int borrowDays) {
        this.recordId = "BR" + String.format("%05d", idCounter++);
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = LocalDateTime.now();
        this.dueDate = borrowDate.plusDays(borrowDays);
        this.isReturned = false;
        this.fineAmount = 0.0;
    }

    public void markReturned() {
        this.returnDate = LocalDateTime.now();
        this.isReturned = true;
        calculateFine();
    }

    public void calculateFine() {
        if (returnDate != null && returnDate.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, returnDate);
            this.fineAmount = daysOverdue * FINE_PER_DAY;
        }
    }

    public long getDaysOverdue() {
        LocalDateTime checkDate = isReturned ? returnDate : LocalDateTime.now();
        if (checkDate.isAfter(dueDate)) {
            return ChronoUnit.DAYS.between(dueDate, checkDate);
        }
        return 0;
    }

    public long getDaysRemaining() {
        if (isReturned) return 0;
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(dueDate)) {
            return ChronoUnit.DAYS.between(now, dueDate);
        }
        return 0;
    }

    public boolean isOverdue() {
        if (isReturned) return false;
        return LocalDateTime.now().isAfter(dueDate);
    }

    // Getters
    public String getRecordId() { return recordId; }
    public String getBookId() { return bookId; }
    public String getMemberId() { return memberId; }
    public LocalDateTime getBorrowDate() { return borrowDate; }
    public LocalDateTime getDueDate() { return dueDate; }
    public LocalDateTime getReturnDate() { return returnDate; }
    public boolean isReturned() { return isReturned; }
    public double getFineAmount() { return fineAmount; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Record ID: ").append(recordId);
        sb.append(" | Book: ").append(bookId);
        sb.append(" | Member: ").append(memberId);
        sb.append(" | Borrowed: ").append(borrowDate.toLocalDate());
        sb.append(" | Due: ").append(dueDate.toLocalDate());
        if (isReturned) {
            sb.append(" | Returned: ").append(returnDate.toLocalDate());
            if (fineAmount > 0) {
                sb.append(" | Fine: $").append(String.format("%.2f", fineAmount));
            }
        } else if (isOverdue()) {
            sb.append(" | OVERDUE by ").append(getDaysOverdue()).append(" days");
        } else {
            sb.append(" | Days remaining: ").append(getDaysRemaining());
        }
        return sb.toString();
    }
}
