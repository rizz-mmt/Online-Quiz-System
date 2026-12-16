import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) throws Exception {

        Connection con = DatabaseConnection.getConnection();

        System.out.println("Database Connected!");

        con.close();
    }
}