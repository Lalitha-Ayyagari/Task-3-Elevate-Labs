// Book.java
class Book {
    private String id;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return "Book[ID=" + id + ", Title=" + title + ", Author=" + author + ", Available=" + isAvailable + "]";
    }
}

// User.java
class User {
    private String id;
    private String name;
    private String borrowedBookId;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBookId = null;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getBorrowedBookId() { return borrowedBookId; }
    public void setBorrowedBookId(String bookId) { this.borrowedBookId = bookId; }

    @Override
    public String toString() {
        return "User[ID=" + id + ", Name=" + name + ", BorrowedBook=" + (borrowedBookId != null ? borrowedBookId : "None") + "]";
    }
}

// Library.java
import java.util.HashMap;
import java.util.Map;

class Library {
    private Map<String, Book> books;
    private Map<String, User> users;

    public Library() {
        books = new HashMap<>();
        users = new HashMap<>();
    }

    // Book management
    public void addBook(Book book) {
        books.put(book.getId(), book);
        System.out.println("Book added: " + book);
    }

    public void removeBook(String bookId) {
        if (books.containsKey(bookId)) {
            books.remove(bookId);
            System.out.println("Book removed: " + bookId);
        } else {
            System.out.println("Book not found: " + bookId);
        }
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library");
        } else {
            System.out.println("Books in library:");
            for (Book book : books.values()) {
                System.out.println(book);
            }
        }
    }

    // User management
    public void addUser(User user) {
        users.put(user.getId(), user);
        System.out.println("User added: " + user);
    }

    public void removeUser(String userId) {
        if (users.containsKey(userId)) {
            users.remove(userId);
            System.out.println("User removed: " + userId);
        } else {
            System.out.println("User not found: " + userId);
        }
    }

    public void displayUsers() {
        if (users.isEmpty()) {
            System.out.println("No users in library");
        } else {
            System.out.println("Library users:");
            for (User user : users.values()) {
                System.out.println(user);
            }
        }
    }

    // Borrowing and returning
    public void borrowBook(String userId, String bookId) {
        User user = users.get(userId);
        Book book = books.get(bookId);

        if (user == null) {
            System.out.println("User not found: " + userId);
            return;
        }
        if (book == null) {
            System.out.println("Book not found: " + bookId);
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is not available: " + bookId);
            return;
        }
        if (user.getBorrowedBookId() != null) {
            System.out.println("User already has a book borrowed");
            return;
        }

        book.setAvailable(false);
        user.setBorrowedBookId(bookId);
        System.out.println("Book " + bookId + " borrowed by user " + userId);
    }

    public void returnBook(String userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found: " + userId);
            return;
        }
        if (user.getBorrowedBookId() == null) {
            System.out.println("User has no borrowed books");
            return;
        }

        Book book = books.get(user.getBorrowedBookId());
        if (book != null) {
            book.setAvailable(true);
            user.setBorrowedBookId(null);
            System.out.println("Book " + book.getId() + " returned by user " + userId);
        }
    }
}

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Display Books");
            System.out.println("4. Add User");
            System.out.println("5. Remove User");
            System.out.println("6. Display Users");
            System.out.println("7. Borrow Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book ID: ");
                    String bookId = scanner.nextLine();
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter book author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(bookId, title, author));
                    break;
                case 2:
                    System.out.print("Enter book ID to remove: ");
                    library.removeBook(scanner.nextLine());
                    break;
                case 3:
                    library.displayBooks();
                    break;
                case 4:
                    System.out.print("Enter user ID: ");
                    String userId = scanner.nextLine();
                    System.out.print("Enter user name: ");
                    String name = scanner.nextLine();
                    library.addUser(new User(userId, name));
                    break;
                case 5:
                    System.out.print("Enter user ID to remove: ");
                    library.removeUser(scanner.nextLine());
                    break;
                case 6:
                    library.displayUsers();
                    break;
                case 7:
                    System.out.print("Enter user ID: ");
                    userId = scanner.nextLine();
                    System.out.print("Enter book ID: ");
                    bookId = scanner.nextLine();
                    library.borrowBook(userId, bookId);
                    break;
                case 8:
                    System.out.print("Enter user ID: ");
                    library.returnBook(scanner.nextLine());
                    break;
                case 9:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}