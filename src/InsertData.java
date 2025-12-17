import java.sql.*;

public class InsertData {
    public static void main(String[] args) {
        String name = "root";
        String pass = "";
        String url = "jdbc:mysql://localhost:3306/lab_java";

        // Correct SQL syntax for multiple rows
        String sql = "INSERT INTO students(id, name, address) VALUES " +
                "(1, 'arpana', 'jarankhu')," +
                "(2, 'sonu', 'banasthali')," +
                "(3, 'shaily', 'samakhusi')," +
                "(4, 'amylee', 'sitapaila')";

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, name, pass);

            // Create statement and execute SQL
            Statement st = con.createStatement();
            st.executeUpdate(sql);

            System.out.println("Data insertion success");

            // Close resources
            st.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
