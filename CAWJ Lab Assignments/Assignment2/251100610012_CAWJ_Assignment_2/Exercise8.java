// 5.Shown below is a Floyd's triangle.
//1
//2 3
//4 5 6
//7 8 9 10
//11 ... ... ... 15
//.
//.
//79 .. .. .. .. .. .. .. .. 91
//a. Write a program to print this triangle
//b. Modify the program to produce the following form of Floyd's triangle
//1
//0 1
//1 0 1
//0 1 0 1
//1 0 1 0 1
package Assignment2;
import java.util.Scanner;

public class Exercise8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter the number of rows for Floyd's Triangle: ");
        int rows = sc.nextInt();


        System.out.println("Floyd's Triangle:");
        printFloydsTriangle(rows);


        System.out.println("Floyd's Triangle with Alternating 1's and 0's:");
        printAlternatingFloydsTriangle(rows);

        sc.close();
    }


    public static void printFloydsTriangle(int rows) {
        int number = 1;

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();
        }
    }


    public static void printAlternatingFloydsTriangle(int rows) {
        for (int i = 1; i <= rows; i++) {
            // Print alternating 1's and 0's
            for (int j = 1; j <= i; j++) {

                if ((i + j) % 2 == 0) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println(); // Move to the next line
        }
    }
}
