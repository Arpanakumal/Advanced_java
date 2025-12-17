import java.sql.*;
import java.util.Scanner;

public class UpdateData {
    public static void main(String[] args) {
        String username = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/lab_java";

        Scanner scanner = new Scanner(System.in);

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, username, password);

            // Ask user for input
            System.out.print("Enter student ID to update: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.print("Enter new name: ");
            String name = scanner.nextLine();

            System.out.print("Enter new address: ");
            String address = scanner.nextLine();

            // Use PreparedStatement for safety
            String sql = "UPDATE students SET name = ?, address = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, address);
            pst.setInt(3, id);

            int rowsUpdated = pst.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Student data updated successfully!");
            } else {
                System.out.println("No student found with the given ID.");
            }

            // Close resources
            pst.close();
            con.close();
            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
