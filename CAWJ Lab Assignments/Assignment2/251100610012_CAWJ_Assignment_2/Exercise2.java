//Taking user input for class problem
package Assignment2;
import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int choice;
        do{
            System.out.println("1. Right angle Triangle");
            System.out.println("2. Right angle Triangle-Reverse");
            System.out.println("3. Pyramid Shape");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if(choice >= 1 && choice <= 3) {
                System.out.print("Enter the size (n): ");
                int n = sc.nextInt();
                int counter = 0;

                switch(choice){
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

                        for(int i = 0; i < n; i++) {
                            for(int space = 0; space < n - i - 1; space++) {
                                System.out.print("  ");
                            }
                            for(int j = 0; j <= i; j++) {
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

        } while(choice != 4);

        sc.close();
    }
}


