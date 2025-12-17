import java.sql.*;
import java.util.Scanner;

public class FormUpdate {
    public static void main(String[] args) {

        String dbUser = "root";
        String dbPass = "";
        String url = "jdbc:mysql://localhost:3306/lab_java";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, dbUser, dbPass);

            String sql = "UPDATE registration_form " +
                    "SET name=?, email=?, address=?, phone=? " +
                    "WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter New Email: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter New Address: ");
            ps.setString(3, sc.nextLine());

            // Phone validation (10 digits)
            String phone;
            while (true) {
                System.out.print("Enter New 10-digit Phone: ");
                phone = sc.nextLine();
                if (phone.matches("\\d{10}")) break;
                System.out.println("Invalid phone number!");
            }
            ps.setString(4, phone);

            ps.setInt(5, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Record updated successfully");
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
