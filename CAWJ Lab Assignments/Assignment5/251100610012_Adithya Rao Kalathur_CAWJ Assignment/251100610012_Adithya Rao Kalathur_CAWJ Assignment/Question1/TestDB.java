//CREATE DATABASE usersdb;
//        USE usersdb;
//
//        CREATE TABLE login (
//        username VARCHAR(50) PRIMARY KEY,
//        password VARCHAR(50) NOT NULL
//        );
//        INSERT INTO login VALUES ('admin', '1234');
//
//        package Question1;

import java.sql.*;

public class TestDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/usersdb", "root", "");
            Statement stm = con.createStatement();
            ResultSet rs = stm.executeQuery("SELECT * FROM login");

            System.out.println("Username\tPassword");
            while (rs.next()) {
                System.out.println(rs.getString(1) + "\t\t" + rs.getString(2));
            }

            rs.close();
            stm.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
