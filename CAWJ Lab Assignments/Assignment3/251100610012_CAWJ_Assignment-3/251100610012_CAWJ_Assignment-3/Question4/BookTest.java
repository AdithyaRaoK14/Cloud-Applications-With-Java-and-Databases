package Question4;

import java.util.Scanner;

public class BookTest {
    public static void main(String[] args) {
        // Authors
        Author author1 = new Author("Robin Sharma", "RobinSharma@gmail.com", "Male");
        Author author2 = new Author("Carl E", "Carle@gmail.com", "Male");
        Author author3 = new Author("Alexandra", "Alexandra@gmail.com", "Female");

        // Books
        Book book1 = new Book("Man who sold his Ferrari", author1, 250.32, "HarperCollins", 50);
        Book book2 = new Book("S AM Club", author1, 500.15, "Penguin", 100);
        Book book3 = new Book("Sorrows of tomorrow", author3, 150.00, "Random House", 10);

        // Book array
        Book[] books = {book1, book2, book3};

        // Scanner for user input
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Find the number of books");
            System.out.println("2. Find author details");
            System.out.println("3. Find books of certain author");
            System.out.println("4. Search for a book and book a copy");
            System.out.println("99. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("Total number of books: " + books.length);
                    break;

                case 2:
                    System.out.print("Enter book name to see author details: ");
                    String bookName = sc.nextLine();
                    boolean found = false;
                    for (Book b : books) {
                        if (b.getName().equalsIgnoreCase(bookName)) {
                            System.out.println("Author details: " + b.getAuthor());
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter author name to see their books: ");
                    String authorName = sc.nextLine();
                    boolean any = false;
                    for (Book b : books) {
                        if (b.getAuthor().toString().toLowerCase().contains(authorName.toLowerCase())) {
                            System.out.println(b);
                            any = true;
                        }
                    }
                    if (!any) {
                        System.out.println("No books found for this author.");
                    }
                    break;

                case 4:
                    System.out.print("Enter book title to search: ");
                    String title = sc.nextLine();
                    boolean bookFound = false;
                    for (Book b : books) {
                        if (b.getName().equalsIgnoreCase(title)) {
                            bookFound = true;
                            System.out.println("Book details: " + b);
                            System.out.print("Enter number of copies required: ");
                            int requestedQty = sc.nextInt();
                            sc.nextLine(); // consume newline

                            if (requestedQty <= b.getQty()) {
                                double totalCost = requestedQty * b.getPrice();
                                System.out.println("Total cost: " + totalCost);
                                b.setQty(b.getQty() - requestedQty);  // Update quantity after booking
                                System.out.println("Updated book quantity: " + b.getQty());
                            } else {
                                System.out.println("Required copies not in stock.");
                            }
                            break;
                        }
                    }

                    if (!bookFound) {
                        System.out.println("Book not found.");
                    }
                    break;

                case 99:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 99);

        sc.close();
    }
}
