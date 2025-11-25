// File: Book.java
import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a book in the library system.
 * Contains comprehensive information about the book including metadata and availability.
 */
public class Book {
    private String id;
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private int publicationYear;
    private BookCategory category;
    private int totalCopies;
    private int availableCopies;
    private String description;
    private String location; // Shelf location
    private LocalDate addedDate;
    private double rating;
    private int ratingCount;

    // Simple constructor for backward compatibility
    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = BookCategory.FICTION;
        this.totalCopies = 1;
        this.availableCopies = 1;
        this.addedDate = LocalDate.now();
        this.rating = 0.0;
        this.ratingCount = 0;
    }

    // Full constructor
    public Book(String id, String isbn, String title, String author, String publisher, 
                int publicationYear, BookCategory category, int totalCopies) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.addedDate = LocalDate.now();
        this.rating = 0.0;
        this.ratingCount = 0;
    }

    // Builder pattern for flexible construction
    public static class Builder {
        private String id;
        private String isbn;
        private String title;
        private String author;
        private String publisher;
        private int publicationYear;
        private BookCategory category = BookCategory.FICTION;
        private int totalCopies = 1;
        private String description;
        private String location;

        public Builder(String id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        public Builder isbn(String isbn) { this.isbn = isbn; return this; }
        public Builder publisher(String publisher) { this.publisher = publisher; return this; }
        public Builder publicationYear(int year) { this.publicationYear = year; return this; }
        public Builder category(BookCategory category) { this.category = category; return this; }
        public Builder totalCopies(int copies) { this.totalCopies = copies; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder location(String location) { this.location = location; return this; }

        public Book build() {
            Book book = new Book(id, isbn, title, author, publisher, publicationYear, category, totalCopies);
            book.setDescription(description);
            book.setLocation(location);
            return book;
        }
    }

    // Availability methods
    public boolean isAvailable() {
        return availableCopies > 0;
    }

    public boolean borrowCopy() {
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }

    public void returnCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
    }

    public void addCopies(int count) {
        totalCopies += count;
        availableCopies += count;
    }

    public void removeCopies(int count) {
        if (count <= availableCopies) {
            totalCopies -= count;
            availableCopies -= count;
        }
    }

    // Rating methods
    public void addRating(double newRating) {
        if (newRating >= 0 && newRating <= 5) {
            double totalRating = rating * ratingCount + newRating;
            ratingCount++;
            rating = totalRating / ratingCount;
        }
    }

    // Legacy compatibility
    public boolean isBorrowed() {
        return !isAvailable();
    }

    public void setBorrowed(boolean borrowed) {
        if (borrowed && availableCopies > 0) {
            availableCopies = 0;
        } else if (!borrowed && availableCopies == 0) {
            availableCopies = 1;
        }
    }

    // Getters
    public String getId() { return id; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public int getPublicationYear() { return publicationYear; }
    public BookCategory getCategory() { return category; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public LocalDate getAddedDate() { return addedDate; }
    public double getRating() { return rating; }
    public int getRatingCount() { return ratingCount; }

    // Setters
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public void setCategory(BookCategory category) { this.category = category; }
    public void setDescription(String description) { this.description = description; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id);
        if (isbn != null) sb.append(" | ISBN: ").append(isbn);
        sb.append(" | Title: ").append(title);
        sb.append(" | Author: ").append(author);
        sb.append(" | Category: ").append(category);
        sb.append(" | Available: ").append(availableCopies).append("/").append(totalCopies);
        if (rating > 0) sb.append(" | Rating: ").append(String.format("%.1f", rating)).append("/5");
        return sb.toString();
    }

    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════╗\n");
        sb.append(String.format("║ %-60s ║%n", "BOOK DETAILS"));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ ID:          %-47s ║%n", id));
        if (isbn != null) sb.append(String.format("║ ISBN:        %-47s ║%n", isbn));
        sb.append(String.format("║ Title:       %-47s ║%n", truncate(title, 47)));
        sb.append(String.format("║ Author:      %-47s ║%n", truncate(author, 47)));
        if (publisher != null) sb.append(String.format("║ Publisher:   %-47s ║%n", truncate(publisher, 47)));
        if (publicationYear > 0) sb.append(String.format("║ Year:        %-47d ║%n", publicationYear));
        sb.append(String.format("║ Category:    %-47s ║%n", category.getDisplayName()));
        sb.append(String.format("║ Copies:      %-47s ║%n", availableCopies + " available of " + totalCopies + " total"));
        if (location != null) sb.append(String.format("║ Location:    %-47s ║%n", location));
        if (rating > 0) sb.append(String.format("║ Rating:      %-47s ║%n", String.format("%.1f/5 (%d reviews)", rating, ratingCount)));
        sb.append("╚══════════════════════════════════════════════════════════════╝");
        return sb.toString();
    }

    private String truncate(String str, int maxLength) {
        if (str == null) return "";
        return str.length() > maxLength ? str.substring(0, maxLength - 3) + "..." : str;
    }
}
