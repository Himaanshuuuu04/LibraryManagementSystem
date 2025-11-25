// File: Reservation.java
import java.time.LocalDateTime;

/**
 * Represents a book reservation made by a member.
 * Used when a book is currently borrowed and a member wants to be notified when it's available.
 */
public class Reservation {
    private static int idCounter = 1;

    public enum Status {
        PENDING("Pending"),
        FULFILLED("Fulfilled"),
        CANCELLED("Cancelled"),
        EXPIRED("Expired");

        private final String displayName;

        Status(String displayName) {
            this.displayName = displayName;
        }

        @Override
        public String toString() {
            return displayName;
        }
    }

    private final String reservationId;
    private final String bookId;
    private final String memberId;
    private final LocalDateTime reservationDate;
    private LocalDateTime expirationDate;
    private Status status;
    private int queuePosition;

    public static final int RESERVATION_HOLD_DAYS = 3;

    public Reservation(String bookId, String memberId) {
        this.reservationId = "RES" + String.format("%05d", idCounter++);
        this.bookId = bookId;
        this.memberId = memberId;
        this.reservationDate = LocalDateTime.now();
        this.status = Status.PENDING;
        this.queuePosition = 0;
    }

    public void fulfill() {
        this.status = Status.FULFILLED;
        this.expirationDate = LocalDateTime.now().plusDays(RESERVATION_HOLD_DAYS);
    }

    public void cancel() {
        this.status = Status.CANCELLED;
    }

    public void expire() {
        this.status = Status.EXPIRED;
    }

    public boolean isActive() {
        return status == Status.PENDING || status == Status.FULFILLED;
    }

    public boolean isExpired() {
        if (status == Status.FULFILLED && expirationDate != null) {
            return LocalDateTime.now().isAfter(expirationDate);
        }
        return status == Status.EXPIRED;
    }

    // Getters and Setters
    public String getReservationId() { return reservationId; }
    public String getBookId() { return bookId; }
    public String getMemberId() { return memberId; }
    public LocalDateTime getReservationDate() { return reservationDate; }
    public LocalDateTime getExpirationDate() { return expirationDate; }
    public Status getStatus() { return status; }
    public int getQueuePosition() { return queuePosition; }

    public void setQueuePosition(int position) {
        this.queuePosition = position;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Reservation ID: ").append(reservationId);
        sb.append(" | Book: ").append(bookId);
        sb.append(" | Member: ").append(memberId);
        sb.append(" | Date: ").append(reservationDate.toLocalDate());
        sb.append(" | Status: ").append(status);
        if (queuePosition > 0) {
            sb.append(" | Queue Position: ").append(queuePosition);
        }
        if (expirationDate != null) {
            sb.append(" | Expires: ").append(expirationDate.toLocalDate());
        }
        return sb.toString();
    }
}
