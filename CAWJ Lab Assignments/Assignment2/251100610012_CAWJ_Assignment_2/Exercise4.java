//3. Write a Java program to move every positive number to the right and every
//negative number to the left of a given array of integers.
package Assignment2;
import java.util.Scanner;
import java.util.Arrays;

public class Exercise4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter " + size + " integers:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        moveNumbers(arr);

        // Sorting the array
        Arrays.sort(arr);

        System.out.println("Array after moving positives to the right, negatives to the left, and sorting:");
        System.out.println(Arrays.toString(arr));

        sc.close();
    }

    public static void moveNumbers(int[] arr) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            if (arr[left] < 0) {
                left++;
            } else if (arr[right] >= 0) {
                right--;
            } else {

                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }
}
