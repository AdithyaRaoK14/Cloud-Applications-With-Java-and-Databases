//2. Write a Java program to find the kth smallest and largest element in a
//given array. Elements in the array can be in any order.
package Assignment2;
import java.util.Scanner;
import java.util.Arrays;

public class Exercise5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter " + size + " integers:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();


        if (k > 0 && k <= size) {

            Arrays.sort(arr);


            int kthSmallest = arr[k - 1];

            int kthLargest = arr[size - k];


            System.out.println("The " + k + "-th smallest element is: " + kthSmallest);
            System.out.println("The " + k + "-th largest element is: " + kthLargest);
        } else {
            System.out.println("k is out of bounds of the array.");
        }

        sc.close();
    }
}
