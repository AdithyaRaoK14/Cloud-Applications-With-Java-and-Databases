package Question1;

import java.util.Scanner;

public class EISTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("Enter details for employee %d:\n", i + 1);

            System.out.print("Employee ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Designation: ");
            String designation = scanner.nextLine();

            System.out.print("Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();

            employees[i] = new Employee(id, name, designation, salary);
            System.out.println();
        }

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Search employee by ID");
            System.out.println("2. Increment salary by 10%");
            System.out.println("3. Display all employees");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter employee ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Employee emp = searchEmployee(employees, searchId);
                    if (emp != null) {
                        System.out.println("Employee found:");
                        emp.display();
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 2:
                    System.out.print("Enter employee ID to increment salary: ");
                    int incId = scanner.nextInt();
                    scanner.nextLine();

                    Employee empInc = searchEmployee(employees, incId);
                    if (empInc != null) {
                        empInc.incrementSalary();
                        System.out.println("Salary incremented:");
                        empInc.display();
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 3:
                    System.out.println("Employee List:");
                    for (Employee e : employees) {
                        e.display();
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
    }

    public static Employee searchEmployee(Employee[] employees, int id) {
        for (Employee e : employees) {
            if (e.getEmployeeId() == id) {
                return e;
            }
        }
        return null;
    }
}
