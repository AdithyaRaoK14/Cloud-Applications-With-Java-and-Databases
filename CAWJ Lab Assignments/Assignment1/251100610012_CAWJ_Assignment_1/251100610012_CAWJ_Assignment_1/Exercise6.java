package day1;
import java.util.Arrays;
import java.util.Scanner;

public class Exercise6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string value");
        String input = sc.nextLine();
        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        StringBuffer sb = new StringBuffer(cleaned);
        String reversed = sb.reverse().toString();
        if (cleaned.equals(reversed)) {
            System.out.println("It is a palindrome.");

        } else {
            System.out.println("It is not a palindrome.");

        }
        sc.close();
    }
}

