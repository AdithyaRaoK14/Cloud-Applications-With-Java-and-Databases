package day1;
import java.util.Arrays;
import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter a string value");
        String input = sc.nextLine();
        char[] chars = input.toCharArray();
        Arrays.sort(chars);
        String sortedString = new String(chars);

        System.out.println("String in alphabetical order:" +sortedString);
        System.out.println("length:" +input.length());

    }
}
