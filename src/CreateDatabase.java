import java.sql.*;

public class CreateDatabase {
    public static void main(String[] args) {
        String name="root";
        String pass="";
        String url = "jdbc:mysql://localhost:3306/";
        String sql = "Create Database lab_java";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn=DriverManager .getConnection(url,name,pass);
            Statement st=conn.createStatement();
            st.executeUpdate(sql);
            System.out.println("Database created successfully");
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}