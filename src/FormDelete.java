import java.sql.*;
import java.util.Scanner;

public class FormDelete {
    public static void main(String[] args) {

        String dbUser = "root";
        String dbPass = "";
        String url = "jdbc:mysql://localhost:3306/lab_java";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, dbUser, dbPass);

            String sql = "DELETE FROM registration_form WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Record deleted successfully");
            } else {
                System.out.println("No record found with this ID");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
