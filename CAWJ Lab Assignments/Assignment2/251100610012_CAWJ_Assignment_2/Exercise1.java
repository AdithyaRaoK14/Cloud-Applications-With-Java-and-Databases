//Hard code for class problem
package Assignment2;
import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("1. Right angle Triangle");
            System.out.println("2. Right angle Triangle-Reverse");
            System.out.println("3. Pyramid Shape");
            System.out.println("4. Exit");
            System.out.println(" Enter choice:");
            choice = sc.nextInt();

            switch(choice){
                case 1: {
                    int n = 5, counter = 0;
                    for (int i = 0; i < n; i++) {
                        for (int j = n - i - 1; j < n; j++) {
                            System.out.print((counter++) + " ");
                        }
                        System.out.println();
                    }

                    break;
                }
                case 2: {
                    int n = 5, counter = 0;
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < n - i; j++) {
                            System.out.print((counter++) + " ");
                        }
                        System.out.println();
                    }
                    break;
                }
                case 3: {
                    int n = 5, counter = 0;
                    for(int i = 0; i < n; i++) {
                        for(int space = 0; space < n - i - 1; space++) {
                            System.out.print("   ");
                        }
                        for(int j = 0; j <= i; j++) {
                            System.out.printf("%3d ", counter++);
                        }
                        System.out.println();
                    }
                    break;
                }

                case 4:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while(choice != 4);
    }
}

