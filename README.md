# 📚 Library Management System

> A comprehensive, feature-rich Library Management System built in Java demonstrating Object-Oriented Programming principles, design patterns, and clean architecture.

[![Java Version](https://img.shields.io/badge/Java-8%2B-orange)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6%2B-blue)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green)](LICENSE)

---

## 📋 Table of Contents

- [Features](#-features)
- [Architecture](#-architecture)
- [Class Diagram](#-class-diagram)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Usage Guide](#-usage-guide)
- [API Reference](#-api-reference)
- [Design Patterns](#-design-patterns)
- [OOP Concepts](#-oop-concepts-demonstrated)

---

## ✨ Features

### Core Features
- 📖 **Book Management** - Add, update, remove, and search books
- 👥 **Member Management** - Register members with different membership types
- 📋 **Borrow/Return System** - Track book borrowing with due dates
- 🔖 **Reservation System** - Reserve books that are currently borrowed
- 💰 **Fine Management** - Automatic fine calculation for overdue books
- 📊 **Statistics & Reports** - View library analytics and reports

### Advanced Features
- 🔍 **Advanced Search** - Search by title, author, ISBN, or category
- 📚 **Multi-copy Support** - Track multiple copies of the same book
- ⭐ **Book Ratings** - Rate and review books
- 🏷️ **Category Classification** - 12 book categories
- 👔 **Role-based Access** - Separate interfaces for Members and Librarians
- ⏰ **Overdue Tracking** - Automatic overdue detection and notifications

---

## 🏗️ Architecture

The system follows a **layered architecture** with clear separation of concerns:

```
┌─────────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                        │
│                      (Main.java)                             │
│              Console UI with Role-based Menus                │
├─────────────────────────────────────────────────────────────┤
│                     SERVICE LAYER                            │
│    ┌─────────────────┐    ┌─────────────────────────┐       │
│    │ ILibraryService │───▶│    LibraryService       │       │
│    │   (Interface)   │    │   (Implementation)      │       │
│    └─────────────────┘    └─────────────────────────┘       │
├─────────────────────────────────────────────────────────────┤
│                      DOMAIN LAYER                            │
│  ┌──────┐ ┌────────┐ ┌──────────────┐ ┌─────────────┐      │
│  │ Book │ │ Member │ │ BorrowRecord │ │ Reservation │      │
│  └──────┘ └────────┘ └──────────────┘ └─────────────┘      │
│  ┌──────┐ ┌──────────┐ ┌─────────────┐ ┌──────────────┐    │
│  │ Fine │ │ Librarian│ │ BookCategory│ │    User      │    │
│  └──────┘ └──────────┘ └─────────────┘ └──────────────┘    │
├─────────────────────────────────────────────────────────────┤
│                    EXCEPTION LAYER                           │
│            LibraryException & Subclasses                     │
└─────────────────────────────────────────────────────────────┘
```

---

## 📐 Class Diagram

```
                          ┌──────────────────┐
                          │    <<abstract>>  │
                          │       User       │
                          ├──────────────────┤
                          │ - userId: String │
                          │ - name: String   │
                          │ - email: String  │
                          │ - phone: String  │
                          │ - isActive: bool │
                          ├──────────────────┤
                          │ + displayRole()  │
                          └────────┬─────────┘
                                   │
                 ┌─────────────────┼─────────────────┐
                 │                                   │
                 ▼                                   ▼
    ┌─────────────────────┐             ┌─────────────────────┐
    │       Member        │             │     Librarian       │
    ├─────────────────────┤             ├─────────────────────┤
    │ - membershipType    │             │ - employeeId        │
    │ - borrowedBooks     │             │ - department        │
    │ - totalFines        │             │ - isAdmin           │
    ├─────────────────────┤             ├─────────────────────┤
    │ + borrowBook()      │             │ + canManageBooks()  │
    │ + returnBook()      │             │ + canWaiveFines()   │
    │ + canBorrowMore()   │             │ + canGenerateRpts() │
    └─────────────────────┘             └─────────────────────┘

    ┌─────────────────────┐             ┌─────────────────────┐
    │        Book         │             │   <<interface>>     │
    ├─────────────────────┤             │  ILibraryService    │
    │ - id: String        │             ├─────────────────────┤
    │ - isbn: String      │             │ + addBook()         │
    │ - title: String     │             │ + borrowBook()      │
    │ - author: String    │             │ + returnBook()      │
    │ - category: Enum    │             │ + searchByTitle()   │
    │ - totalCopies: int  │             │ + reserveBook()     │
    │ - rating: double    │             │ + issueFine()       │
    ├─────────────────────┤             │ + getStatistics()   │
    │ + isAvailable()     │             └──────────┬──────────┘
    │ + borrowCopy()      │                        │
    │ + returnCopy()      │                        ▼
    │ + addRating()       │             ┌─────────────────────┐
    └─────────────────────┘             │   LibraryService    │
                                        │  (Implementation)   │
    ┌─────────────────────┐             ├─────────────────────┤
    │    BorrowRecord     │             │ - books: Map        │
    ├─────────────────────┤             │ - members: Map      │
    │ - recordId          │             │ - borrowRecords     │
    │ - bookId            │             │ - reservations      │
    │ - memberId          │             │ - fines             │
    │ - borrowDate        │             └─────────────────────┘
    │ - dueDate           │
    │ - returnDate        │
    ├─────────────────────┤
    │ + isOverdue()       │
    │ + calculateFine()   │
    │ + getDaysRemaining()│
    └─────────────────────┘
```

---

## 📁 Project Structure

```
LibraryManagementSystem/
├── pom.xml                          # Maven configuration
├── README.md                        # This documentation
└── src/
    └── main/
        └── java/
            ├── Main.java            # Entry point & Console UI
            ├── Book.java            # Book entity with Builder pattern
            ├── BookCategory.java    # Enum for book categories
            ├── User.java            # Abstract base class for users
            ├── Member.java          # Library member entity
            ├── Librarian.java       # Staff member entity
            ├── BorrowRecord.java    # Borrowing transaction record
            ├── Reservation.java     # Book reservation entity
            ├── Fine.java            # Fine entity for penalties
            ├── ILibraryService.java # Service interface
            ├── LibraryService.java  # Service implementation
            └── LibraryException.java # Custom exceptions
```

### File Descriptions

| File | Description |
|------|-------------|
| `Main.java` | Application entry point with console-based UI, handles user authentication and menu navigation |
| `Book.java` | Represents a book with properties like ISBN, title, author, category, copies, and ratings. Includes Builder pattern |
| `BookCategory.java` | Enum defining 12 book categories (Fiction, Science, Technology, etc.) |
| `User.java` | Abstract base class defining common user properties and behaviors |
| `Member.java` | Extends User, represents library members with membership types and borrowing capabilities |
| `Librarian.java` | Extends User, represents staff with administrative privileges |
| `BorrowRecord.java` | Tracks borrowing transactions with dates, overdue calculations, and fine computation |
| `Reservation.java` | Manages book reservations with queue positions and statuses |
| `Fine.java` | Handles fines for overdue, lost, or damaged books with payment tracking |
| `ILibraryService.java` | Interface defining all library operations |
| `LibraryService.java` | Complete implementation of library business logic |
| `LibraryException.java` | Custom exception hierarchy for error handling |

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 8+** (JDK 17 recommended)
- **Maven 3.6+** (optional, for build management)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/LibraryManagementSystem.git
   cd LibraryManagementSystem
   ```

2. **Verify Java installation**
   ```bash
   java -version
   javac -version  # Must show javac, not just java
   ```

### Running the Application

#### Option 1: Using Maven (Recommended)
```bash
# Compile and run
mvn clean compile exec:java

# Or separately
mvn compile
mvn exec:java
```

#### Option 2: Using Java Directly
```bash
# Navigate to source directory
cd src/main/java

# Compile all files
javac *.java

# Run the application
java Main
```

#### Option 3: Create Executable JAR
```bash
# Package the application
mvn clean package

# Run the JAR
java -jar target/library-management-system-2.0.0-jar-with-dependencies.jar
```

---

## 📖 Usage Guide

### Login System

The application supports two types of users:

| Role | Login ID Format | Example | Capabilities |
|------|-----------------|---------|--------------|
| **Member** | Any registered ID | `M001`, `M002` | Borrow, return, reserve books, pay fines |
| **Librarian** | Starts with "LIB" | `LIB001`, `LIB002` | All member functions + admin features |

### Sample Users (Pre-loaded)

| ID | Name | Type | Membership |
|----|------|------|------------|
| M001 | Alice Johnson | Member | Premium |
| M002 | Bob Smith | Member | Standard |
| M003 | Carol White | Member | Student |

### Member Menu Options

```
╔══════════════════════════════════════════════════════════════╗
║                     MEMBER DASHBOARD                         ║
╠══════════════════════════════════════════════════════════════╣
║  BOOKS                                                       ║
║  1.  Browse All Books          - View complete catalog       ║
║  2.  Search Books              - Find by title/author/etc.   ║
║  3.  View Available Books      - Only books in stock         ║
║  4.  View Book Details         - Detailed book information   ║
╠══════════════════════════════════════════════════════════════╣
║  MY ACCOUNT                                                  ║
║  5.  Borrow a Book             - Check out a book            ║
║  6.  Return a Book             - Return borrowed book        ║
║  7.  My Borrowed Books         - Current borrows             ║
║  8.  My Borrow History         - All past transactions       ║
╠══════════════════════════════════════════════════════════════╣
║  RESERVATIONS                                                ║
║  9.  Reserve a Book            - Queue for unavailable book  ║
║  10. My Reservations           - View reservation status     ║
║  11. Cancel Reservation        - Cancel pending reservation  ║
╠══════════════════════════════════════════════════════════════╣
║  FINES                                                       ║
║  12. View My Fines             - See outstanding fines       ║
║  13. Pay Fine                  - Make a payment              ║
╚══════════════════════════════════════════════════════════════╝
```

### Librarian Additional Features

- **Add/Update/Remove Books** - Full catalog management
- **View All Members** - Member directory and details
- **Process Transactions** - Borrow/return for any member
- **Manage Fines** - Issue, collect, or waive fines
- **View Statistics** - Library-wide analytics
- **Overdue Reports** - Track overdue books and members

---

## 📚 API Reference

### ILibraryService Interface

#### Book Management
```java
void addBook(Book book)                    // Add a new book
void updateBook(Book book)                 // Update book details
void removeBook(String bookId)             // Remove a book
Book getBook(String bookId)                // Get book by ID
List<Book> viewAllBooks()                  // Get all books
List<Book> getAvailableBooks()             // Get available books only
```

#### Search Operations
```java
List<Book> searchByTitle(String title)           // Search by title
List<Book> searchByAuthor(String author)         // Search by author
List<Book> searchByCategory(BookCategory cat)    // Search by category
List<Book> searchByIsbn(String isbn)             // Search by ISBN
List<Book> advancedSearch(String query)          // Multi-field search
```

#### Member Management
```java
void registerMember(Member member)               // Register new member
void updateMember(Member member)                 // Update member info
void deactivateMember(String memberId)           // Deactivate account
Member getMember(String memberId)                // Get member by ID
List<Member> getAllMembers()                     // Get all members
List<Member> getMembersWithOverdueBooks()        // Get overdue members
```

#### Borrow/Return Operations
```java
BorrowRecord borrowBook(String bookId, String memberId)  // Borrow a book
BorrowRecord returnBook(String bookId, String memberId)  // Return a book
List<BorrowRecord> getBorrowHistory(String memberId)     // Member's history
List<BorrowRecord> getActiveBorrows(String memberId)     // Current borrows
List<BorrowRecord> getAllOverdueRecords()                // All overdue
```

#### Reservation Operations
```java
Reservation reserveBook(String bookId, String memberId)  // Make reservation
void cancelReservation(String reservationId)             // Cancel reservation
List<Reservation> getMemberReservations(String memberId) // Member's reservations
void processReservationQueue(String bookId)              // Process queue
```

#### Fine Management
```java
Fine issueFine(String memberId, String bookId, FineType type, double amount)
void payFine(String fineId, double amount)               // Make payment
void waiveFine(String fineId, String reason)             // Waive a fine
List<Fine> getMemberFines(String memberId)               // Member's fines
double getTotalUnpaidFines(String memberId)              // Total owed
```

---

## 🎨 Design Patterns

### 1. Builder Pattern (Book.java)
Used for flexible book construction with optional parameters.

```java
Book book = new Book.Builder("101", "Clean Code", "Robert C. Martin")
    .isbn("978-0132350884")
    .publisher("Prentice Hall")
    .publicationYear(2008)
    .category(BookCategory.TECHNOLOGY)
    .totalCopies(3)
    .build();
```

### 2. Factory Pattern (Implicit)
Membership types act as factories for member configurations.

```java
public enum MembershipType {
    BASIC("Basic", 3, 14),      // 3 books, 14 days
    STANDARD("Standard", 5, 21), // 5 books, 21 days
    PREMIUM("Premium", 10, 30),  // 10 books, 30 days
    STUDENT("Student", 7, 28);   // 7 books, 28 days
}
```

### 3. Strategy Pattern (Fine Calculation)
Different fine types with their own calculation strategies.

```java
public enum FineType {
    OVERDUE("Overdue Book", 0.50),      // Per day
    LOST_BOOK("Lost Book", 25.00),      // Fixed
    DAMAGED_BOOK("Damaged Book", 15.00) // Fixed
}
```

### 4. Interface Segregation (ILibraryService)
Clean interface defining all service operations, allowing for multiple implementations.

---

## 🎓 OOP Concepts Demonstrated

### 1. Encapsulation
- Private fields with public getters/setters
- Internal state management (e.g., `availableCopies` in Book)

```java
public class Book {
    private int availableCopies;  // Private state
    
    public boolean borrowCopy() {  // Controlled access
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }
}
```

### 2. Inheritance
- `User` (abstract) → `Member`, `Librarian`
- Shared properties and behaviors in base class

```java
public abstract class User {
    protected String userId;
    protected String name;
    public abstract void displayRole();
}

public class Member extends User {
    @Override
    public void displayRole() {
        System.out.println("Role: Library Member");
    }
}
```

### 3. Polymorphism
- Method overriding (`displayRole()`)
- Interface implementation (`ILibraryService`)

### 4. Abstraction
- Abstract `User` class
- `ILibraryService` interface hiding implementation details

### 5. Composition
- `LibraryService` contains collections of `Book`, `Member`, `BorrowRecord`
- `Member` contains list of borrowed book IDs

---

## 📊 Data Models

### Book Categories
| Code | Category | Description |
|------|----------|-------------|
| FIC | Fiction | Novels, short stories |
| NF | Non-Fiction | Factual books |
| SCI | Science | Scientific literature |
| TECH | Technology | Computing, engineering |
| HIST | History | Historical texts |
| BIO | Biography | Life stories |
| SH | Self-Help | Personal development |
| MYS | Mystery | Detective, thriller |
| ROM | Romance | Love stories |
| CHD | Children | Kids' books |
| EDU | Education | Academic texts |
| REF | Reference | Encyclopedias, dictionaries |

### Membership Types
| Type | Max Books | Borrow Period | Best For |
|------|-----------|---------------|----------|
| Basic | 3 | 14 days | Casual readers |
| Standard | 5 | 21 days | Regular members |
| Premium | 10 | 30 days | Avid readers |
| Student | 7 | 28 days | Students |

### Fine Types
| Type | Amount | Trigger |
|------|--------|---------|
| Overdue | $0.50/day | Book returned late |
| Lost Book | $25.00 | Book not returned |
| Damaged | $15.00 | Book returned damaged |

---

## ⚠️ Exception Handling

Custom exceptions for clear error handling:

| Exception | When Thrown |
|-----------|-------------|
| `BookNotFoundException` | Book ID doesn't exist |
| `MemberNotFoundException` | Member ID doesn't exist |
| `BookNotAvailableException` | No copies available |
| `BorrowLimitExceededException` | Member at max books |
| `UnpaidFinesException` | Fines exceed threshold |
| `InvalidOperationException` | Operation not allowed |
| `ValidationException` | Invalid input data |
| `DuplicateEntryException` | ID already exists |

---

## 🔮 Future Enhancements

- [ ] Database persistence (MySQL/PostgreSQL)
- [ ] REST API with Spring Boot
- [ ] Web UI with React/Angular
- [ ] Email notifications
- [ ] Barcode/QR code scanning
- [ ] Mobile app integration
- [ ] Advanced analytics dashboard
- [ ] Multi-library support

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📞 Support

For questions or issues, please open an issue on GitHub.

---

<p align="center">Made with ❤️ for learning OOP in Java</p>
