// File: User.java
public abstract class User {
    protected String userId;
    protected String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }
    
    public abstract void displayRole(); // Abstract method
}