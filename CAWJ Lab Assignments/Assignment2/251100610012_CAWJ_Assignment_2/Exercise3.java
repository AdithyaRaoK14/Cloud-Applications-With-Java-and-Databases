//Adding username and password,Taking user input for class problem
package Assignment2;
import java.util.Scanner;

public class Exercise3 {
    static String[] User = {"admin", "user"};
    static String[] password = {"msis", "mahe"};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean loggedIn = false;

        // Limit to 3 login attempts
        for (int attempts = 1; attempts <= 3; attempts++) {
            System.out.print("Enter username: ");
            String enteredUser = sc.nextLine();
            System.out.print("Enter password: ");
            String enteredPass = getPassword();  // Get the password while masking input

            // Check if the entered credentials match any in the arrays
            loggedIn = checkCredentials(enteredUser, enteredPass);

            if (loggedIn) {
                break; // Exit the loop if login is successful
            } else {
                System.out.println("Invalid username or password. Please try again.");
                if (attempts == 3) {
                    System.out.println("Too many failed attempts. Exiting program.");
                    sc.close();
                    return; // Exit the program if login fails 3 times
                }
            }
        }

        // If logged in, show the menu
        if (loggedIn) {
            int choice;
            do {
                System.out.println("1. Right angle Triangle");
                System.out.println("2. Right angle Triangle-Reverse");
                System.out.println("3. Pyramid Shape");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                if (choice >= 1 && choice <= 3) {
                    System.out.print("Enter the size (n): ");
                    int n = sc.nextInt();
                    int counter = 0;

                    switch (choice) {
                        case 1: {
                            for (int i = 0; i < n; i++) {
                                for (int j = n - i - 1; j < n; j++) {
                                    System.out.print((counter++) + " ");
                                }
                                System.out.println();
                            }
                            break;
                        }
                        case 2: {
                            for (int i = 0; i < n; i++) {
                                for (int j = 0; j < n - i; j++) {
                                    System.out.print((counter++) + " ");
                                }
                                System.out.println();
                            }
                            break;
                        }
                        case 3: {
                            for (int i = 0; i < n; i++) {
                                for (int space = 0; space < n - i - 1; space++) {
                                    System.out.print("  ");
                                }
                                for (int j = 0; j <= i; j++) {
                                    System.out.printf("%3d ", counter++);
                                }
                                System.out.println();
                            }
                            break;
                        }
                    }
                } else if (choice == 4) {
                    System.out.println("Exiting program.");
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 4);
        }

        sc.close();
    }

    // Check if the username and password match any in the database
    public static boolean checkCredentials(String enteredUser, String enteredPass) {
        for (int i = 0; i < User.length; i++) {
            if (enteredUser.equals(User[i]) && enteredPass.equals(password[i])) {
                return true;
            }
        }
        return false;
    }

    // Method to mask password input using System.console()
    public static String getPassword() {
        // Check if the console is available (standard terminal)
        char[] passwordChars = null;
        try {
            passwordChars = System.console().readPassword("Enter password: ");
        } catch (Exception e) {
            System.out.println("Password input is not supported in this environment.");
            return "";  // Return empty string if console is not available
        }

        return new String(passwordChars);
    }
}
