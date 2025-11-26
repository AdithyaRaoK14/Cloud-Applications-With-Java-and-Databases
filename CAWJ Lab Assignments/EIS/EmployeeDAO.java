package Lab5;

import java.sql.*;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;


public class EmployeeDAO {
    private static final Logger logger = Logger.getLogger(EmployeeDAO.class.getName());
    private Connection conn = null;
    private PreparedStatement ps = null;
    private PreparedStatement ps1 = null;

    public void prepareDAO() {
        try{
            conn = DBConnection.getConnection();
            String query = "INSERT INTO employee (id, name, salary) VALUES (?, ?, ?)";
            ps = conn.prepareStatement(query);
            String query1 = "UPDATE employee SET salary=? WHERE id=?";
            ps1 = conn.prepareStatement(query1);
            FileHandler fh = new FileHandler("employeeApp.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
        }catch (Exception e){
            System.out.println(e);
        }
    }

    public void insertEmployee(int id, String name, double salary) {
        try {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);
            int rows = ps.executeUpdate();
            logger.info(rows + " employee(s) inserted successfully.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error inserting employee: ", e);
        }
    }

    public void fetchAllEmployees() {
        String query = "SELECT * FROM employee";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                logger.info("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Salary: " + rs.getDouble("salary"));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching employees: ", e);
        }
    }

    public void searchEmployeeBName(String s){
        String query = "SELECT * FROM employee where name like '"+s+"%'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                logger.info("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Salary: " + rs.getDouble("salary"));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching employees: ", e);
        }
    }

    public void searchEmployeeBID(int id){
        String query = "SELECT * FROM employee where id ="+id;
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                logger.info("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Salary: " + rs.getDouble("salary"));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching employees: ", e);
        }
    }

    public void updateEmployeeSalary(double salary, int id){
        try {
            ps1.setDouble(1, salary);
            ps1.setInt(2, id);
            int rows = ps1.executeUpdate();
            logger.info(rows + " employee salary updated successfully.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error updating employee: ", e);
        }
    }
    public void deleteEmployeeRecord(int id){
        try(Statement stmt = conn.createStatement()){
            int rows = stmt.executeUpdate("Delete from employee where id=" + id);
            logger.info(rows + " employee record deleted successfully.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error deleting employee: ", e);
        }
    }

}
