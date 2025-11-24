package day1;

public class Exercise3 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);;
        int sum = a+b+c;
        for(int i = 0; i < args.length; i++) {
            System.out.println(args[i]);
        }
        System.out.println("Sum:" +sum);
        System.out.println();
    }

}


