import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/rbac_db",
                    "rbacuser",
                    "Achu2006"
            );
            String hashedInput = PasswordUtil.hashPassword(password);

            PreparedStatement ps = con.prepareStatement(
                    "SELECT role FROM users WHERE username=? AND password=?"
            );

            ps.setString(1, username);
            ps.setString(2, hashedInput);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login successful");
                System.out.println("Role: " + rs.getString("role"));

                if (rs.getString("role").equals("ADMIN")) {
                    System.out.println("Admin Dashboard Access");
                } else {
                    System.out.println("User Dashboard Access");
                }
            } else {
                System.out.println("Invalid credentials");
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
