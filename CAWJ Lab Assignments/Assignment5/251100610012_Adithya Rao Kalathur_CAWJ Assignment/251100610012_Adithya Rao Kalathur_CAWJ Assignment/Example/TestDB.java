package Example;

import java.sql.*;

public class TestDB {

    private static Connection con;
    private static Statement stm;
    private static ResultSet rs;

    public static void loadDriver(){
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("loaded driver successfully");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static void createConnection(){
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void generateStatement(){
        try {
            stm = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void display(){
        try {
            rs = stm.executeQuery("select * from login");
            while (rs.next()){
                System.out.print("name: " +rs.getString(1) +"\t");
                System.out.print("password: " +rs.getString(2));
                System.out.println();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void closeObjects(){

        try {
            rs.close();
            stm.close();
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {

        loadDriver();
        createConnection();
        generateStatement();
        display();
        closeObjects();

    }
}
