import java.sql.*;
import java.util.Scanner;

public class FormInsert {
    public static void main(String[] args) {

        String dbUser = "root";
        String dbPass = "";
        String url = "jdbc:mysql://localhost:3306/lab_java";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, dbUser, dbPass);

            String sql = "INSERT INTO registration_form " +
                    "(id, name, username, email, address, phone, password) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            // Taking input from user
            System.out.print("Enter ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Username: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Enter Email: ");
            ps.setString(4, sc.nextLine());

            System.out.print("Enter Address: ");
            ps.setString(5, sc.nextLine());

            // ✅ Phone validation (10 digits)
            String phone;
            while (true) {
                System.out.print("Enter 10-digit phone number: ");
                phone = sc.nextLine();

                if (phone.matches("\\d{10}")) {
                    break;
                } else {
                    System.out.println("Invalid phone number! Must be exactly 10 digits.");
                }
            }
            ps.setString(6, phone);

            System.out.print("Enter Password: ");
            ps.setString(7, sc.nextLine());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Data inserted successfully");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
