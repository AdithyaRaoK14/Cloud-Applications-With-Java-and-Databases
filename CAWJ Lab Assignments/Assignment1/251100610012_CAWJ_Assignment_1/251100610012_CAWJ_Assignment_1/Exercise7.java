package day1;
import java.util.Scanner;
public class Exercise7 {




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input string
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Step 2: Convert to lowercase for easy checking
        input = input.toLowerCase();

        int vowelCount = 0;

        // Step 3: Check each character
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelCount++;
            }
        }

        // Step 4: Display result
        System.out.println("Number of vowels: " + vowelCount);

        sc.close();
    }
}