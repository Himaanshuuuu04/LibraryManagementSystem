// File: Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ILibraryService library = new LibraryService();
        Scanner scanner = new Scanner(System.in);

        // Seed some data
        library.addBook(new Book("101", "The Great Gatsby", "F. Scott Fitzgerald"));
        library.addBook(new Book("102", "Clean Code", "Robert C. Martin"));

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    library.viewAllBooks().forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Enter Book ID: ");
                    String bId = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    String uId = scanner.nextLine();
                    library.borrowBook(bId, uId);
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    String rId = scanner.nextLine();
                    library.returnBook(rId);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
