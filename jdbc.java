
import java.sql.*;

public class jdbc {

    // Database connection details
    private static final String URL =
            "jdbc:mysql://localhost:3306/skinova_db";

    private static final String USER = "root";

    private static final String PASSWORD = "YOUR PASSWORD";


    // Reusable database connection method
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }


    // Main method
    public static void main(String[] args) {

        // Database connection test
        try (Connection con = getConnection()) {

            System.out.println("================================");
            System.out.println("SKINOVA DATABASE CONNECTED!");
            System.out.println("Java - MySQL Connection Successful");
            System.out.println("================================");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());
        }
    }
}
