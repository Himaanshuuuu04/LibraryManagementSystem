// File: LibraryService.java
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibraryService implements ILibraryService {
    private List<Book> books;

    public LibraryService() {
        this.books = new ArrayList<>();
    }

    @Override
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    @Override
    public void borrowBook(String bookId, String userId) {
        Optional<Book> bookOpt = findBookById(bookId);
        
        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            if (!book.isBorrowed()) {
                book.setBorrowed(true);
                System.out.println("User " + userId + " successfully borrowed " + book.getTitle());
            } else {
                System.out.println("Error: Book is already borrowed.");
            }
        } else {
            System.out.println("Error: Book not found.");
        }
    }

    @Override
    public void returnBook(String bookId) {
        Optional<Book> bookOpt = findBookById(bookId);
        
        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            if (book.isBorrowed()) {
                book.setBorrowed(false);
                System.out.println("Book returned: " + book.getTitle());
            } else {
                System.out.println("Error: This book wasn't borrowed.");
            }
        } else {
            System.out.println("Error: Book not found.");
        }
    }

    @Override
    public List<Book> viewAllBooks() {
        return books;
    }

    // Helper method (Private - Encapsulation in action)
    private Optional<Book> findBookById(String id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }
}
