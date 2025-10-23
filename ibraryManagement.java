import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Author: " + author;
    }
}

public class LibraryManagement {
    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Book Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    public static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is empty!");
        } else {
            System.out.println("Books in the library:");
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public static void searchBook() {
        System.out.print("Enter Book Title to search: ");
        sc.nextLine(); // consume newline
        String searchTitle = sc.nextLine();
        boolean found = false;

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(searchTitle)) {
                System.out.println("Book Found: " + book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found!");
        }
    }

    public static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        int id = sc.nextInt();
        boolean removed = books.removeIf(book -> book.id == id);

        if (removed) {
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book ID not found!");
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: searchBook(); break;
                case 4: removeBook(); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!"); break;
            }
        } while (choice != 5);
    }
}
