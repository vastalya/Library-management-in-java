import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private int id;
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return isBorrowed; }

    public void borrowBook() { this.isBorrowed = true; }
    public void returnBook() { this.isBorrowed = false; }

    public void display() {
        System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author +
                           " | Status: " + (isBorrowed ? "Borrowed" : "Available"));
    }
}

public class LibraryManagementSystem {
    private ArrayList<Book> books = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        books.add(new Book(id, title, author));
        System.out.println("✅ Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("\n--- Book List ---");
            for (Book b : books) {
                b.display();
            }
        }
    }

    public void borrowBook() {
        System.out.print("Enter Book ID to borrow: ");
        int id = sc.nextInt();
        for (Book b : books) {
            if (b.getId() == id) {
                if (!b.isBorrowed()) {
                    b.borrowBook();
                    System.out.println("✅ You borrowed: " + b.getTitle());
                } else {
                    System.out.println("❌ Book is already borrowed.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    public void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        for (Book b : books) {
            if (b.getId() == id) {
                if (b.isBorrowed()) {
                    b.returnBook();
                    System.out.println("✅ Book returned: " + b.getTitle());
                } else {
                    System.out.println("❌ Book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    public void menu() {
        int choice;
        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> borrowBook();
                case 4 -> returnBook();
                case 5 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    public static void main(String[] args) {
        new LibraryManagementSystem().menu();
    }
}
