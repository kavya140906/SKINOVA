
import java.sql.*;
import java.util.Scanner;

public class user {

    // SIGNUP
    public void signup(Scanner sc) {

        System.out.println("\n========== SKINOVA SIGNUP ==========");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        System.out.print("Enter your skin type: ");
        String skinType = sc.nextLine();

        String query = "INSERT INTO users "
                + "(name, email, password_hash, skin_type) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = jdbc.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, skinType);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("\nSignup successful!");
                System.out.println("Welcome to SKINOVA, " + name + "!");
            }

        } catch (SQLException e) {
            System.out.println("Signup failed: " + e.getMessage());
        }
    }


    // LOGIN
    public boolean login(Scanner sc) {

        System.out.println("\n========== SKINOVA LOGIN ==========");

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        String query = "SELECT * FROM users WHERE email = ? AND password_hash = ?";

        try (Connection con = jdbc.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nLogin successful!");
                System.out.println("Welcome back, " + rs.getString("name") + "!");

                return true;
            } else {

                System.out.println("\nInvalid email or password!");
                return false;
            }

        } catch (SQLException e) {

            System.out.println("Login failed: " + e.getMessage());
            return false;
        }
    }
}
