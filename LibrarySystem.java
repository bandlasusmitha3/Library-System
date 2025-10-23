import java.util.*;

// Class 1: Book
class Book {
    String title;
    String author;
    boolean isIssued;

    // Constructor
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }
}

// Class 2: User
class User {
    String name;

    // Constructor
    User(String name) {
        this.name = name;
    }
}

// Class 3: Library
class Library {
    ArrayList<Book> books = new ArrayList<>();

    // Add book to library
    void addBook(Book book) {
        books.add(book);
    }

    // Show all books
    void showBooks() {
        System.out.println("\nAvailable Books:");
        for (Book b : books) {
            System.out.println("- " + b.title + " by " + b.author + (b.isIssued ? " (Issued)" : ""));
        }
    }

    // Issue book
    void issueBook(String title, User user) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && !b.isIssued) {
                b.isIssued = true;
                System.out.println(user.name + " issued the book: " + b.title);
                return;
            }
        }
        System.out.println("Book not available or already issued!");
    }

    // Return book
    void returnBook(String title, User user) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && b.isIssued) {
                b.isIssued = false;
                System.out.println(user.name + " returned the book: " + b.title);
                return;
            }
        }
        System.out.println("Invalid return or book not found!");
    }
}

// Main class
public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books
        library.addBook(new Book("Java Programming", "James Gosling"));
        library.addBook(new Book("Python Basics", "Guido van Rossum"));
        library.addBook(new Book("C++ Guide", "Bjarne Stroustrup"));

        // Create user
        User user1 = new User("Susmitha");

        // Display all books
        library.showBooks();

        // Issue and return books
        library.issueBook("Python Basics", user1);
        library.showBooks();

        library.returnBook("Python Basics", user1);
        library.showBooks();
    }
}
