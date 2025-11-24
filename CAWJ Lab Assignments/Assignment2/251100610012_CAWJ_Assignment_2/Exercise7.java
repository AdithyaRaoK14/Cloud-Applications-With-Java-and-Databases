//4.Display a question to user allow the user to answer the question. Allow 3
//chances to user. If correct answer display "Good" else display correct
package Assignment2;
import java.util.Scanner;

public class Exercise7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String correctAnswer = "Java";
        String question = "What is the programming language used for Android development?";
        int maxAttempts = 3;
        boolean answeredCorrectly = false;


        for (int attempts = 1; attempts <= maxAttempts; attempts++) {
            System.out.println(question);
            String userAnswer = sc.nextLine().trim();

            if (userAnswer.equalsIgnoreCase(correctAnswer)) {
                System.out.println("Good");
                answeredCorrectly = true;
                break;
            } else {
                System.out.println("Incorrect. Try again.");
            }
        }


        if (!answeredCorrectly) {
            System.out.println("The correct answer is: " + correctAnswer);
        }

        sc.close();
    }
}
