package Question3;

import java.util.ArrayList;
import java.util.Scanner;

public class TestBook {
    private static ArrayList<Book> books = new ArrayList<>();
    private static ArrayList<Author> authors = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Book Store Menu ---");
            System.out.println("1. Create an Author");
            System.out.println("2. Create a Book");
            System.out.println("3. Display all Books");
            System.out.println("4. Update Book Price and Quantity");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    createAuthor(scanner);
                    break;
                case 2:
                    createBook(scanner);
                    break;
                case 3:
                    displayBooks();
                    break;
                case 4:
                    updateBook(scanner);
                    break;
                case 5:
                    System.out.println("Exiting the program...");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Method to create an Author
    private static void createAuthor(Scanner scanner) {
        System.out.print("Enter author's name: ");
        String name = scanner.nextLine();
        System.out.print("Enter author's email: ");
        String email = scanner.nextLine();
        System.out.print("Enter author's gender (M/F): ");
        char gender = scanner.next().charAt(0);
        scanner.nextLine();  // consume newline

        Author author = new Author(name, email, gender);
        authors.add(author);
        System.out.println("Author created: " + author);
    }

    // Method to create a Book
    private static void createBook(Scanner scanner) {
        if (authors.isEmpty()) {
            System.out.println("No authors available! Create an author first.");
            return;
        }

        // Display authors
        System.out.println("\nSelect an Author from the list:");
        for (int i = 0; i < authors.size(); i++) {
            System.out.println((i + 1) + ". " + authors.get(i).getName());
        }

        System.out.print("Enter the author number: ");
        int authorIndex = scanner.nextInt() - 1;
        scanner.nextLine();  // consume newline

        // Get book details
        System.out.print("Enter the book name: ");
        String bookName = scanner.nextLine();
        System.out.print("Enter the book price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter the quantity: ");
        int qty = scanner.nextInt();
        scanner.nextLine();  // consume newline

        Book book = new Book(bookName, authors.get(authorIndex), price, qty);
        books.add(book);
        System.out.println("Book created: " + book);
    }

    // Method to display all books
    private static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nList of Books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Method to update book price and quantity
    private static void updateBook(Scanner scanner) {
        if (books.isEmpty()) {
            System.out.println("No books to update.");
            return;
        }

        // Display books
        System.out.println("\nSelect a Book to update:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i).getName());
        }

        System.out.print("Enter the book number: ");
        int bookIndex = scanner.nextInt() - 1;
        scanner.nextLine();  // consume newline

        System.out.print("Enter the new price: ");
        double newPrice = scanner.nextDouble();
        System.out.print("Enter the new quantity: ");
        int newQty = scanner.nextInt();
        scanner.nextLine();  // consume newline

        Book book = books.get(bookIndex);
        book.setPrice(newPrice);
        book.setQty(newQty);

        System.out.println("Updated Book: " + book);
    }
}
