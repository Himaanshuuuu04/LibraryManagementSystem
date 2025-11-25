// File: ILibraryService.java
import java.util.List;

public interface ILibraryService {
    void addBook(Book book);
    void borrowBook(String bookId, String userId);
    void returnBook(String bookId);
    List<Book> viewAllBooks();
}
