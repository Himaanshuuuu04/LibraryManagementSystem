// File: Librarian.java
import java.time.LocalDate;

/**
 * Represents a librarian staff member who can manage the library system.
 * Has elevated privileges compared to regular members.
 */
public class Librarian extends User {
    private String employeeId;
    private LocalDate hireDate;
    private String department;
    private boolean isAdmin;
    private String email;
    private String phone;

    public Librarian(String userId, String name, String employeeId) {
        super(userId, name);
        this.employeeId = employeeId;
        this.hireDate = LocalDate.now();
        this.department = "General";
        this.isAdmin = false;
    }

    public Librarian(String userId, String name, String employeeId, String department, boolean isAdmin) {
        super(userId, name);
        this.employeeId = employeeId;
        this.hireDate = LocalDate.now();
        this.department = department;
        this.isAdmin = isAdmin;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Librarian" + (isAdmin ? " (Administrator)" : ""));
    }

    public boolean canManageBooks() {
        return true;
    }

    public boolean canManageMembers() {
        return true;
    }

    public boolean canWaiveFines() {
        return isAdmin;
    }

    public boolean canGenerateReports() {
        return true;
    }

    public boolean canManageLibrarians() {
        return isAdmin;
    }

    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public LocalDate getHireDate() { return hireDate; }
    public String getDepartment() { return department; }
    public boolean isAdmin() { return isAdmin; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void setDepartment(String department) { this.department = department; }
    public void setAdmin(boolean admin) { isAdmin = admin; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Librarian ID: ").append(userId);
        sb.append(" | Employee ID: ").append(employeeId);
        sb.append(" | Name: ").append(name);
        sb.append(" | Department: ").append(department);
        if (isAdmin) {
            sb.append(" | [ADMIN]");
        }
        return sb.toString();
    }
}
