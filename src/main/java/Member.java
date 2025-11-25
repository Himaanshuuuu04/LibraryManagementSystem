// File: Member.java
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library member who can borrow and reserve books.
 * Tracks membership details, borrowed books, and fines.
 */
public class Member extends User {
    public enum MembershipType {
        BASIC("Basic", 3, 14),
        STANDARD("Standard", 5, 21),
        PREMIUM("Premium", 10, 30),
        STUDENT("Student", 7, 28);

        private final String displayName;
        private final int maxBooks;
        private final int borrowDays;

        MembershipType(String displayName, int maxBooks, int borrowDays) {
            this.displayName = displayName;
            this.maxBooks = maxBooks;
            this.borrowDays = borrowDays;
        }

        public String getDisplayName() { return displayName; }
        public int getMaxBooks() { return maxBooks; }
        public int getBorrowDays() { return borrowDays; }
    }

    private String memberId;
    private MembershipType membershipType;
    private LocalDate membershipStartDate;
    private LocalDate membershipExpiryDate;
    private List<String> currentBorrowedBookIds;
    private List<String> borrowHistory;
    private double totalFines;
    private double paidFines;
    private int totalBooksBorrowed;

    public static final int DEFAULT_MEMBERSHIP_YEARS = 1;

    public Member(String userId, String name) {
        super(userId, name);
        this.memberId = userId;
        this.membershipType = MembershipType.BASIC;
        this.membershipStartDate = LocalDate.now();
        this.membershipExpiryDate = membershipStartDate.plusYears(DEFAULT_MEMBERSHIP_YEARS);
        this.currentBorrowedBookIds = new ArrayList<>();
        this.borrowHistory = new ArrayList<>();
        this.totalFines = 0.0;
        this.paidFines = 0.0;
        this.totalBooksBorrowed = 0;
    }

    public Member(String userId, String name, MembershipType membershipType) {
        this(userId, name);
        this.membershipType = membershipType;
    }

    public Member(String userId, String name, String email, String phone, MembershipType membershipType) {
        super(userId, name, email, phone);
        this.memberId = userId;
        this.membershipType = membershipType;
        this.membershipStartDate = LocalDate.now();
        this.membershipExpiryDate = membershipStartDate.plusYears(DEFAULT_MEMBERSHIP_YEARS);
        this.currentBorrowedBookIds = new ArrayList<>();
        this.borrowHistory = new ArrayList<>();
        this.totalFines = 0.0;
        this.paidFines = 0.0;
        this.totalBooksBorrowed = 0;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Library Member (" + membershipType.getDisplayName() + ")");
    }

    // Book borrowing methods
    public boolean canBorrowMore() {
        return currentBorrowedBookIds.size() < membershipType.getMaxBooks();
    }

    public int getRemainingBorrowSlots() {
        return membershipType.getMaxBooks() - currentBorrowedBookIds.size();
    }

    public boolean borrowBook(String bookId) {
        if (canBorrowMore() && !currentBorrowedBookIds.contains(bookId)) {
            currentBorrowedBookIds.add(bookId);
            borrowHistory.add(bookId);
            totalBooksBorrowed++;
            return true;
        }
        return false;
    }

    public boolean returnBook(String bookId) {
        return currentBorrowedBookIds.remove(bookId);
    }

    public boolean hasBorrowedBook(String bookId) {
        return currentBorrowedBookIds.contains(bookId);
    }

    // Membership methods
    public boolean isMembershipValid() {
        return LocalDate.now().isBefore(membershipExpiryDate) && isActive;
    }

    public void renewMembership(int years) {
        if (LocalDate.now().isAfter(membershipExpiryDate)) {
            membershipExpiryDate = LocalDate.now().plusYears(years);
        } else {
            membershipExpiryDate = membershipExpiryDate.plusYears(years);
        }
    }

    public void upgradeMembership(MembershipType newType) {
        this.membershipType = newType;
    }

    public int getDaysUntilExpiry() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), membershipExpiryDate);
    }

    // Fine methods
    public void addFine(double amount) {
        this.totalFines += amount;
    }

    public void payFine(double amount) {
        this.paidFines += Math.min(amount, getOutstandingFines());
    }

    public double getOutstandingFines() {
        return totalFines - paidFines;
    }

    public boolean hasOutstandingFines() {
        return getOutstandingFines() > 0;
    }

    // Getters
    public String getMemberId() { return memberId; }
    public MembershipType getMembershipType() { return membershipType; }
    public LocalDate getMembershipStartDate() { return membershipStartDate; }
    public LocalDate getMembershipExpiryDate() { return membershipExpiryDate; }
    public List<String> getCurrentBorrowedBookIds() { return new ArrayList<>(currentBorrowedBookIds); }
    public List<String> getBorrowHistory() { return new ArrayList<>(borrowHistory); }
    public double getTotalFines() { return totalFines; }
    public double getPaidFines() { return paidFines; }
    public int getTotalBooksBorrowed() { return totalBooksBorrowed; }
    public int getCurrentBorrowedCount() { return currentBorrowedBookIds.size(); }
    public int getMaxBorrowLimit() { return membershipType.getMaxBooks(); }
    public int getBorrowDays() { return membershipType.getBorrowDays(); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Member ID: ").append(userId);
        sb.append(" | Name: ").append(name);
        sb.append(" | Type: ").append(membershipType.getDisplayName());
        sb.append(" | Books: ").append(currentBorrowedBookIds.size()).append("/").append(membershipType.getMaxBooks());
        if (getOutstandingFines() > 0) {
            sb.append(" | Fines: $").append(String.format("%.2f", getOutstandingFines()));
        }
        if (!isMembershipValid()) {
            sb.append(" | [EXPIRED]");
        }
        return sb.toString();
    }

    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════╗\n");
        sb.append(String.format("║ %-60s ║%n", "MEMBER DETAILS"));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Member ID:      %-44s ║%n", userId));
        sb.append(String.format("║ Name:           %-44s ║%n", name));
        if (email != null) sb.append(String.format("║ Email:          %-44s ║%n", email));
        if (phone != null) sb.append(String.format("║ Phone:          %-44s ║%n", phone));
        sb.append(String.format("║ Membership:     %-44s ║%n", membershipType.getDisplayName()));
        sb.append(String.format("║ Valid Until:    %-44s ║%n", membershipExpiryDate));
        sb.append(String.format("║ Books Borrowed: %-44s ║%n", currentBorrowedBookIds.size() + "/" + membershipType.getMaxBooks()));
        sb.append(String.format("║ Total Borrowed: %-44d ║%n", totalBooksBorrowed));
        sb.append(String.format("║ Outstanding:    $%-43.2f ║%n", getOutstandingFines()));
        sb.append(String.format("║ Status:         %-44s ║%n", isMembershipValid() ? "Active" : "Expired/Inactive"));
        sb.append("╚══════════════════════════════════════════════════════════════╝");
        return sb.toString();
    }
}