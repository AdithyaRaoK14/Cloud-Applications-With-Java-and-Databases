package Example;

import java.util.Scanner;

public class DisplayBook {

    private DBClass db = null;
    private Scanner sc = new Scanner(System.in);

    public DisplayBook(){

        getRecord();
        
        int choice;
        try{
            do{
                System.out.println("******* Book Info *****");
                System.out.println("1. First");
                System.out.println("2. Last");
                System.out.println("3. Next");
                System.out.println("4. Previous");
                System.out.println("5. Exit");
                System.out.println("Enter your choice");
                choice = sc.nextInt();
                System.out.println();

                switch (choice) {
                    case 1:
                        
                        break;
                    case 2:
                        
                        break;
                    case 3:
                        
                        break;
                    case 4:
                        
                        break;
                }
            }while(choice!=5);
        }catch(Exception e){
            System.out.println(e);
        }

        db.closeObject();

        System.out.println("Thank you for using Bookinfo App....");
    }
    public void getRecord(){

        db = new DBClass();
        String drivername = "com.mysql.jdbc.Driver";
        String databasename = "jdbc:mysql://localhost:3306/bookdb";

        if(db.loadDriver(drivername) == 1){
            System.out.println("successfully loaded driver....");
        }

        if(db.createConnection(databasename) == 1){
            System.out.println("successfully connected database....");
        }

        if(db.getStatement() == 1){
            System.out.println("successfully created statement object....");
        }

        String sql = "select * from bookinfo";
        db.retrieveRecord(sql);
    }

    public static void main(String[] args) {
        new DisplayBook();
    }
}
