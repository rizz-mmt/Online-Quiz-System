import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3308/onlinequiz";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "root";

    public static Connection getConnection()
            throws Exception {
    	Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD);
    }
}