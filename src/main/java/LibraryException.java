// File: LibraryException.java
/**
 * Base exception class for library-related errors.
 */
public class LibraryException extends RuntimeException {
    private final String errorCode;

    public LibraryException(String message) {
        super(message);
        this.errorCode = "LIB_ERROR";
    }

    public LibraryException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public LibraryException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "LIB_ERROR";
    }

    public String getErrorCode() {
        return errorCode;
    }
}

/**
 * Exception thrown when a requested book is not found.
 */
class BookNotFoundException extends LibraryException {
    public BookNotFoundException(String bookId) {
        super("Book not found with ID: " + bookId, "BOOK_NOT_FOUND");
    }
}

/**
 * Exception thrown when a requested member is not found.
 */
class MemberNotFoundException extends LibraryException {
    public MemberNotFoundException(String memberId) {
        super("Member not found with ID: " + memberId, "MEMBER_NOT_FOUND");
    }
}

/**
 * Exception thrown when trying to borrow an unavailable book.
 */
class BookNotAvailableException extends LibraryException {
    public BookNotAvailableException(String bookId) {
        super("Book is not available for borrowing: " + bookId, "BOOK_NOT_AVAILABLE");
    }

    public BookNotAvailableException(String bookId, String reason) {
        super("Book " + bookId + " is not available: " + reason, "BOOK_NOT_AVAILABLE");
    }
}

/**
 * Exception thrown when a member exceeds their borrow limit.
 */
class BorrowLimitExceededException extends LibraryException {
    public BorrowLimitExceededException(String memberId, int limit) {
        super("Member " + memberId + " has reached the maximum borrow limit of " + limit + " books", "BORROW_LIMIT_EXCEEDED");
    }
}

/**
 * Exception thrown when a member has unpaid fines.
 */
class UnpaidFinesException extends LibraryException {
    public UnpaidFinesException(String memberId, double amount) {
        super("Member " + memberId + " has unpaid fines of $" + String.format("%.2f", amount), "UNPAID_FINES");
    }
}

/**
 * Exception thrown for invalid operations.
 */
class InvalidOperationException extends LibraryException {
    public InvalidOperationException(String message) {
        super(message, "INVALID_OPERATION");
    }
}

/**
 * Exception thrown when validation fails.
 */
class ValidationException extends LibraryException {
    public ValidationException(String message) {
        super(message, "VALIDATION_ERROR");
    }
}

/**
 * Exception thrown when a duplicate entry is detected.
 */
class DuplicateEntryException extends LibraryException {
    public DuplicateEntryException(String entityType, String id) {
        super(entityType + " with ID " + id + " already exists", "DUPLICATE_ENTRY");
    }
}
