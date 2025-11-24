//CREATE DATABASE StudentDB;
//USE StudentDB;
//
//CREATE TABLE studentinfo (
//        studentid INT PRIMARY KEY,
//        name VARCHAR(50),
//branch VARCHAR(50),
//semester INT
//);
//INSERT INTO studentinfo VALUES (1, 'Adithya', 'CSE', 5);

        package Question3;

import java.util.Scanner;

public class StudentApp {

    private DBClass db = null;
    private Scanner sc = new Scanner(System.in);

    public StudentApp() {
        db = new DBClass();
        String drivername = "com.mysql.jdbc.Driver";
        String databasename = "jdbc:mysql://localhost:3306/StudentDB";

        if (db.loadDriver(drivername) == 1)
            System.out.println(" Driver loaded successfully.");
        if (db.createConnection(databasename) == 1)
            System.out.println(" Connected to StudentDB.");
        if (db.getStatement() == 1)
            System.out.println(" Statement created successfully.");

        int choice;
        do {
            System.out.println("\n======= STUDENT MENU =======");
            System.out.println("1. Insert Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    insertStudent();
                    break;
                case 2:
                    deleteStudent();
                    break;
                case 3:
                    displayStudents();
                    break;
                case 4:
                    System.out.println(" Exiting... Thank you!");
                    break;
                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        } while (choice != 4);

        db.closeObject();
    }

    // =============== INSERT ===============
    public void insertStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        System.out.print("Enter Semester: ");
        int sem = sc.nextInt();

        String sql = "INSERT INTO studentinfo VALUES (" + id + ", '" + name + "', '" + branch + "', " + sem + ")";
        int result = db.executeUpdate(sql);

        if (result > 0)
            System.out.println(" Student inserted successfully!");
        else
            System.out.println(" Error inserting student.");
    }

    // =============== DELETE ===============
    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        // First check if student exists
        String checkSql = "SELECT * FROM studentinfo WHERE studentid=" + id;
        db.retrieveRecord(checkSql);
        try {
            if (db.rs.next()) {
                String deleteSql = "DELETE FROM studentinfo WHERE studentid=" + id;
                int result = db.executeUpdate(deleteSql);
                if (result > 0)
                    System.out.println(" Student deleted successfully!");
                else
                    System.out.println(" Error while deleting student.");
            } else {
                System.out.println(" Student ID not found in database!");
            }
        } catch (Exception e) {
            System.out.println("Delete Error: " + e);
        }
    }

    // =============== DISPLAY ===============
    public void displayStudents() {
        String sql = "SELECT * FROM studentinfo";
        db.retrieveRecord(sql);

        System.out.println("\n STUDENT DETAILS");
        System.out.println("---------------------------");
        try {
            boolean hasData = false;
            while (db.rs.next()) {
                hasData = true;
                System.out.println("Student ID: " + db.rs.getInt("studentid"));
                System.out.println("Name      : " + db.rs.getString("name"));
                System.out.println("Branch    : " + db.rs.getString("branch"));
                System.out.println("Semester  : " + db.rs.getInt("semester"));
                System.out.println("---------------------------");
            }
            if (!hasData)
                System.out.println(" No records found.");
        } catch (Exception e) {
            System.out.println("Display Error: " + e);
        }
    }

    // =============== MAIN ===============
    public static void main(String[] args) {
        new StudentApp();
    }
}
