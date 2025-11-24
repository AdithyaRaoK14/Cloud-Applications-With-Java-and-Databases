package Question1;

import java.sql.*;

public class DBClass {

    private Connection con = null;
    private Statement stm = null;
    public ResultSet rs = null;

    public DBClass() { }

    public int loadDriver(String driver) {
        try {
            Class.forName(driver);
            return 1;
        } catch (Exception e) {
            System.out.println("Driver load error: " + e);
            return -1;
        }
    }

    public int createConnection(String dbname) {
        try {
            con = DriverManager.getConnection(dbname, "root", "");
            return 1;
        } catch (Exception e) {
            System.out.println("Connection error: " + e);
            return -1;
        }
    }

    public int getStatement() {
        try {
            stm = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            return 1;
        } catch (Exception e) {
            System.out.println("Statement error: " + e);
            return -1;
        }
    }

    public void retrieveRecord(String sql) {
        try {
            rs = stm.executeQuery(sql);
        } catch (Exception e) {
            System.out.println("Query error: " + e);
        }
    }

    public int executeUpdate(String sql) {
        try {
            return stm.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Update error: " + e);
            return -1;
        }
    }

    public void closeObject() {
        try {
            if (rs != null) rs.close();
            if (stm != null) stm.close();
            if (con != null) con.close();
        } catch (Exception e) {
            System.out.println("Close error: " + e);
        }
    }
}
