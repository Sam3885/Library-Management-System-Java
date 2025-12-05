import java.util.*;

public class LibrarySystem {

    private static Map<String, Book> books = new HashMap<>();
    private static Map<String, User> users = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View All Books");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1 -> addBook();
                case 2 -> addUser();
                case 3 -> searchBook();
                case 4 -> issueBook();
                case 5 -> returnBook();
                case 6 -> viewAllBooks();
                case 7 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // --------------------- BOOK FUNCTIONS ---------------------

    private static void addBook() {
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();

        books.put(id, new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    private static void searchBook() {
        System.out.print("Enter Book ID to search: ");
        String id = scanner.nextLine();

        Book book = books.get(id);
        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book not found!");
        }
    }

    private static void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        System.out.println("\n--- Book List ---");
        books.values().forEach(System.out::println);
    }

    // --------------------- USER FUNCTIONS ---------------------

    private static void addUser() {
        System.out.print("Enter User ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        users.put(id, new User(id, name));
        System.out.println("User added successfully!");
    }

    // --------------------- ISSUE / RETURN ---------------------

    private static void issueBook() {
        System.out.print("User ID: ");
        String userId = scanner.nextLine();
        User user = users.get(userId);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        System.out.print("Book ID to issue: ");
        String bookId = scanner.nextLine();
        Book book = books.get(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Book is already issued!");
            return;
        }

        book.issue();
        user.issueBook();
        System.out.println("Book issued successfully!");
    }

    private static void returnBook() {
        System.out.print("User ID: ");
        String userId = scanner.nextLine();
        User user = users.get(userId);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        System.out.print("Book ID to return: ");
        String bookId = scanner.nextLine();
        Book book = books.get(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("Book is already available!");
            return;
        }

        book.returnBook();
        user.returnBook();

        System.out.println("Book returned successfully!");
    }
}
