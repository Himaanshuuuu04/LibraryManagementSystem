// File: Fine.java
import java.time.LocalDateTime;

/**
 * Represents a fine issued to a member for overdue books or other violations.
 */
public class Fine {
    private static int idCounter = 1;

    public enum FineType {
        OVERDUE("Overdue Book", BorrowRecord.FINE_PER_DAY),
        LOST_BOOK("Lost Book", 25.00),
        DAMAGED_BOOK("Damaged Book", 15.00),
        LATE_RETURN("Late Return", 0.50);

        private final String description;
        private final double baseAmount;

        FineType(String description, double baseAmount) {
            this.description = description;
            this.baseAmount = baseAmount;
        }

        public String getDescription() { return description; }
        public double getBaseAmount() { return baseAmount; }
    }

    public enum PaymentStatus {
        UNPAID("Unpaid"),
        PAID("Paid"),
        WAIVED("Waived"),
        PARTIAL("Partially Paid");

        private final String displayName;

        PaymentStatus(String displayName) {
            this.displayName = displayName;
        }

        @Override
        public String toString() { return displayName; }
    }

    private final String fineId;
    private final String memberId;
    private final String bookId;
    private final FineType fineType;
    private final LocalDateTime issuedDate;
    private double amount;
    private double paidAmount;
    private PaymentStatus status;
    private LocalDateTime paidDate;
    private String notes;

    public Fine(String memberId, String bookId, FineType fineType, double amount) {
        this.fineId = "FN" + String.format("%05d", idCounter++);
        this.memberId = memberId;
        this.bookId = bookId;
        this.fineType = fineType;
        this.amount = amount;
        this.paidAmount = 0;
        this.issuedDate = LocalDateTime.now();
        this.status = PaymentStatus.UNPAID;
    }

    public Fine(String memberId, String bookId, FineType fineType) {
        this(memberId, bookId, fineType, fineType.getBaseAmount());
    }

    public void pay(double payment) {
        this.paidAmount += payment;
        if (paidAmount >= amount) {
            this.status = PaymentStatus.PAID;
            this.paidDate = LocalDateTime.now();
        } else {
            this.status = PaymentStatus.PARTIAL;
        }
    }

    public void payFull() {
        pay(amount - paidAmount);
    }

    public void waive(String reason) {
        this.status = PaymentStatus.WAIVED;
        this.notes = reason;
        this.paidDate = LocalDateTime.now();
    }

    public double getRemainingAmount() {
        return Math.max(0, amount - paidAmount);
    }

    public boolean isPaid() {
        return status == PaymentStatus.PAID || status == PaymentStatus.WAIVED;
    }

    // Getters
    public String getFineId() { return fineId; }
    public String getMemberId() { return memberId; }
    public String getBookId() { return bookId; }
    public FineType getFineType() { return fineType; }
    public LocalDateTime getIssuedDate() { return issuedDate; }
    public double getAmount() { return amount; }
    public double getPaidAmount() { return paidAmount; }
    public PaymentStatus getStatus() { return status; }
    public LocalDateTime getPaidDate() { return paidDate; }
    public String getNotes() { return notes; }

    public void setNotes(String notes) { this.notes = notes; }
    public void setAmount(double amount) { this.amount = amount; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Fine ID: ").append(fineId);
        sb.append(" | Member: ").append(memberId);
        sb.append(" | Book: ").append(bookId);
        sb.append(" | Type: ").append(fineType.getDescription());
        sb.append(" | Amount: $").append(String.format("%.2f", amount));
        sb.append(" | Status: ").append(status);
        if (status == PaymentStatus.PARTIAL) {
            sb.append(" | Paid: $").append(String.format("%.2f", paidAmount));
            sb.append(" | Remaining: $").append(String.format("%.2f", getRemainingAmount()));
        }
        return sb.toString();
    }
}
