package Lab5;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class DBConnection {

    private static final Logger logger = Logger.getLogger(DBConnection.class.getName());
    private static Connection connection = null;

    static {
        try {
            Properties props = new Properties();
            InputStream input = new FileInputStream("D:\\Aug_2025\\ME_CAWJ\\CAWJ_examples\\CAWJ_2025\\src\\Lab5\\db.properties");
            props.load(input);

            String driver = props.getProperty("db.driver");
            String url = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");

            Class.forName(driver);
            connection = DriverManager.getConnection(url, username, password);

            logger.info("Database connection established successfully.");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Database connection failed: ", e);
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
