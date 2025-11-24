package Example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBClass {

    private Connection con = null;
    private Statement stm = null;
    public ResultSet rs = null;

    public DBClass(){

    }
    public int loadDriver(String driver){
        try{
            Class.forName(driver);
            return 1;
        }
        catch(Exception e){
            return -1;
        }
    }

    public int createConnection(String dbname){
        try{
            con = DriverManager.getConnection(dbname,"root","");
            return 1;
        }
        catch(Exception e){
            System.out.println(e);
            return -1;
        }
    }

    public int getStatement(){
        try{
            stm = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            //stm = con.createStatement();
            return 1;
        }
        catch(Exception e){
            System.out.println(e);
            return -1;
        }
    }

    public void retrieveRecord(String sql){
        try{
            rs = stm.executeQuery(sql);
        }
        catch(Exception e){
            System.out.println("Exception: "+e);
        }
    }

    public void closeObject(){
        try{
            rs.close();
            stm.close();
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
