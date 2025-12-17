import java.sql.*;

public class ConnectionExample{
    public  static void main(String[] args) {
        String name="root";
        String pass="";
        String url="jdbc:mysql://localhost:3306/";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url,name,pass);
            System.out.println("Connection Success");

        }
        catch (Exception e){
            System.out.println(e.getMessage());

        }
    }
}