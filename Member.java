// File: Member.java
public class Member extends User {
    public Member(String userId, String name) {
        super(userId, name);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Library Member");
    }
}