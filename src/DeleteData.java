import java.sql.*;
import java.util.Scanner;

public class DeleteData {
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

            // Ask user for the student ID to delete
            System.out.print("Enter the student ID to delete: ");
            int id = scanner.nextInt();

            // Use PreparedStatement to safely delete
            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            int rowsDeleted = pst.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Student deleted successfully!");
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
