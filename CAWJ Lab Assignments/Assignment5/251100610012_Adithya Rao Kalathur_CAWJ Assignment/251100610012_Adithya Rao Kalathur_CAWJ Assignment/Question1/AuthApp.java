package Question1;

import java.util.Scanner;

public class AuthApp {

    private DBClass db = null;
    private Scanner sc = new Scanner(System.in);

    public AuthApp() {
        db = new DBClass();
        String drivername = "com.mysql.jdbc.Driver";
        String databasename = "jdbc:mysql://localhost:3306/usersdb";

        if (db.loadDriver(drivername) == 1)
            System.out.println(" Driver loaded successfully.");
        if (db.createConnection(databasename) == 1)
            System.out.println(" Connected to database.");
        if (db.getStatement() == 1)
            System.out.println(" Statement created successfully.");

        int choice;
        do {
            System.out.println("\n===== Authentication System =====");
            System.out.println("1. Login");
            System.out.println("2. Signup");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    signup();
                    break;
                case 3:
                    System.out.println(" Exiting... Goodbye!");
                    break;
                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        } while (choice != 3);

        db.closeObject();
    }

    public void login() {
        System.out.print("Enter username: ");
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        String sql = "SELECT * FROM login WHERE username='" + user + "' AND password='" + pass + "'";
        db.retrieveRecord(sql);

        try {
            if (db.rs.next()) {
                System.out.println("\n Login successful. Welcome " + user + "!");
                mainMenu(user);
            } else {
                System.out.println(" Invalid username or password.");
            }
        } catch (Exception e) {
            System.out.println("Login error: " + e);
        }
    }

    public void signup() {
        System.out.print("Enter new username: ");
        String user = sc.nextLine();
        System.out.print("Enter new password: ");
        String pass = sc.nextLine();

        String check = "SELECT * FROM login WHERE username='" + user + "'";
        db.retrieveRecord(check);

        try {
            if (db.rs.next()) {
                System.out.println(" Username already exists! Try another.");
            } else {
                String insert = "INSERT INTO login VALUES('" + user + "','" + pass + "')";
                int result = db.executeUpdate(insert);
                if (result > 0)
                    System.out.println(" Account created successfully!");
                else
                    System.out.println(" Error while creating account.");
            }
        } catch (Exception e) {
            System.out.println("Signup error: " + e);
        }
    }

    public void mainMenu(String username) {
        int choice;
        do {
            System.out.println("\n=== MAIN MENU (" + username + ") ===");
            System.out.println("1. View Profile");
            System.out.println("2. Change Password");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("👤 Username: " + username);
                    break;
                case 2:
                    changePassword(username);
                    break;
                case 3:
                    System.out.println(" Logging out...");
                    break;
                default:
                    System.out.println(" Invalid choice!");
            }
        } while (choice != 3);
    }

    public void changePassword(String username) {
        System.out.print("Enter new password: ");
        String newPass = sc.nextLine();

        String sql = "UPDATE login SET password='" + newPass + "' WHERE username='" + username + "'";
        int result = db.executeUpdate(sql);

        if (result > 0)
            System.out.println(" Password updated successfully!");
        else
            System.out.println(" Failed to update password.");
    }

    public static void main(String[] args) {
        new AuthApp();
    }
}
