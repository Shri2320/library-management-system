package Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfig {
    private static String url = "jdbc:mysql://localhost:3306/LibraryManagement";
    private static String name = "root";
    private static String password = "Shri@123";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url,name,password);
    }
}
