//CREATE DATABASE bookdb;
//        USE bookdb;
//
//        CREATE TABLE bookinfo (
//        bookid INT PRIMARY KEY,
//        title VARCHAR(100),
//        author VARCHAR(100),
//        price DOUBLE
//        );
//        INSERT INTO bookinfo VALUES (1, 'Java Basics', 'James Gosling', 450.00);

        package Question2;

import java.util.Scanner;

public class MenuDrivenApp {

    private DBClass db = null;
    private Scanner sc = new Scanner(System.in);

    public MenuDrivenApp() {
        db = new DBClass();
        String drivername = "com.mysql.jdbc.Driver";
        String databasename = "jdbc:mysql://localhost:3306/bookdb";

        if (db.loadDriver(drivername) == 1)
            System.out.println(" Driver loaded successfully.");
        if (db.createConnection(databasename) == 1)
            System.out.println(" Connected to database.");
        if (db.getStatement() == 1)
            System.out.println(" Statement created successfully.");

        int choice;
        do {
            System.out.println("\n======= BOOK MENU =======");
            System.out.println("1. Insert Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    insertBook();
                    break;
                case 2:
                    deleteBook();
                    break;
                case 3:
                    displayBooks();
                    break;
                case 4:
                    System.out.println(" Exiting... Thank you!");
                    break;
                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        } while (choice != 4);

        db.closeObject();
    }

    // =============== Insert Book ===============
    public void insertBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        String sql = "INSERT INTO bookinfo VALUES (" + id + ", '" + title + "', '" + author + "', " + price + ")";
        int result = db.executeUpdate(sql);

        if (result > 0)
            System.out.println(" Book inserted successfully!");
        else
            System.out.println(" Error inserting book.");
    }

    // =============== Delete Book ===============
    public void deleteBook() {
        System.out.print("Enter Book ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM bookinfo WHERE bookid=" + id;
        int result = db.executeUpdate(sql);

        if (result > 0)
            System.out.println(" Book deleted successfully!");
        else
            System.out.println(" Book not found or could not be deleted.");
    }

    // =============== Display All Books ===============
    public void displayBooks() {
        String sql = "SELECT * FROM bookinfo";
        db.retrieveRecord(sql);

        System.out.println("\n List of Books:");
        System.out.println("---------------------------");
        try {
            while (db.rs.next()) {
                System.out.println("ID: " + db.rs.getInt("bookid"));
                System.out.println("Title: " + db.rs.getString("title"));
                System.out.println("Author: " + db.rs.getString("author"));
                System.out.println("Price: " + db.rs.getDouble("price"));
                System.out.println("---------------------------");
            }
        } catch (Exception e) {
            System.out.println("Display Error: " + e);
        }
    }

    // =============== Main ===============
    public static void main(String[] args) {
        new MenuDrivenApp();
    }
}
