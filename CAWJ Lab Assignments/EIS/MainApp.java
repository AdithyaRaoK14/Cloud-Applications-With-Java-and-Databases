package Lab5;

public class MainApp {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        dao.prepareDAO();
        dao.insertEmployee(1, "Alice", 50000);
        dao.insertEmployee(2, "Bob", 60000);
        dao.fetchAllEmployees();
        dao.searchEmployeeBName("A");
        dao.searchEmployeeBID(2);
        dao.updateEmployeeSalary(70000, 2);
        dao.fetchAllEmployees();
        dao.deleteEmployeeRecord(2);
        dao.fetchAllEmployees();
    }
}
