package day1;

import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter a string value");
        String msg = sc.nextLine();
        System.out.println("Received data:" +msg);
        System.out.println("length:" +msg.length());

    }
}
