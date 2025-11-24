package LabTest_251100610012;

import java.util.Scanner;

public class TestStaff {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter number of Staffs: ");
//        int n = scanner.nextInt();
//        scanner.nextLine();
//
//        Staff[] staff = new Staff[n];
//
//        for (int i = 0; i < n; i++) {
//            System.out.printf("Enter details for staff %d:\n", i + 1);
//
//            System.out.print("Name: ");
//            String name = scanner.nextLine();
//
//            System.out.print("Code: ");
//            String code = scanner.nextLine();
//
//            staff[i] = new Staff(name, code);
//            System.out.println();
//        }
        Staff staff1 = new Staff("Harshith", "1");
        Staff staff2 = new Staff("Adithya", "2");
        Staff staff3 = new Staff("Suhas", "3");
        Staff staff4 = new Staff("Robin", "4");
        Staff staff5 = new Staff("Mohan", "5");
        Staff staff6 = new Staff("Sohan", "6");
        Staff staff7 = new Staff("Rohan", "7");
        Staff staff8 = new Staff("Vaibhav", "8");
        Staff staff9= new Staff("Tejas","9");
        Staff staff10= new Staff("Harish","10");

        Teacher teacher1=new Teacher("Math","IEEE");
        Teacher teacher2=new Teacher("Bio","IEEE");
        Teacher teacher3=new Teacher("Science","IEEE");
        Teacher teacher4=new Teacher("History","IEEE");
        Teacher teacher5=new Teacher("Geology","IEEE");
        Teacher teacher6=new Teacher("Physics","IEEE");
        Teacher teacher7=new Teacher("English","IEEE");
        Teacher teacher8=new Teacher("Social Science","IEEE");
        Teacher teacher9=new Teacher("Java","IEEE");
        Teacher teacher10=new Teacher("PDV","IEEE");


        Staff[] staffs = {staff1, staff2, staff3,staff4,staff5,staff6,staff7,staff8,staff9,staff10};
        Teacher[] teachers = {teacher1,teacher2,teacher3,teacher4,teacher5,teacher6,teacher7,teacher8,teacher9,teacher10};
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Display Employee detail Based on code and name");
            System.out.println("2. Display all employees");
//            System.out.println("3. Delete an employee");

            System.out.println("99. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {


                case 1:
                    System.out.print("Display Employee detail Based on code and name ");
                    String staffName = sc.nextLine();
                    boolean found = false;
                    for (Staff b : staffs) {
                        if (b.getName().equalsIgnoreCase(staffName)) {
                            System.out.println("Employee details: " + b.getName() +b.getCode());
                            found = true;
                        } else if (b.getCode().equalsIgnoreCase(staffName)) {
                            System.out.println("Employee details: " + b.getName() +b.getCode());
                            found = true;

                        }
                    }
                    if (!found) {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 2:
                    System.out.println("Employee List:");
                    for (Staff e : staffs) {
                        e.display();
                    }
                    break;

                case 99:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 99);

        sc.close();
    }
}
