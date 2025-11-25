// File: User.java
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Abstract base class for all users in the library system.
 * Provides common functionality for members and librarians.
 */
public abstract class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String phone;
    protected String address;
    protected LocalDateTime createdAt;
    protected LocalDateTime lastLoginAt;
    protected boolean isActive;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.createdAt = LocalDateTime.now();
        this.isActive = true;
    }

    public User(String userId, String name, String email, String phone) {
        this(userId, name);
        this.email = email;
        this.phone = phone;
    }

    public abstract void displayRole();

    public void updateLastLogin() {
        this.lastLoginAt = LocalDateTime.now();
    }

    public void deactivate() {
        this.isActive = false;
    }

    public void activate() {
        this.isActive = true;
    }

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getLastLoginAt() { return lastLoginAt; }
    public boolean isActive() { return isActive; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
}