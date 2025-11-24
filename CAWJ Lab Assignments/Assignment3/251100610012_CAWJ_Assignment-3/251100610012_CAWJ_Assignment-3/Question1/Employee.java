package Question1;

public class Employee {
    private int employeeId;
    private String name;
    private String designation;
    private double salary;

    public Employee(int employeeId, String name, String designation, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public void display() {
        System.out.printf("ID: %d, Name: %s, Designation: %s, Salary: %.2f\n", employeeId, name, designation, salary);
    }

    public void incrementSalary() {
        salary = salary * 1.10;
    }
}
