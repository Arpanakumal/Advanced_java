import java.sql.*;

public class Form {
    public static void main(String[] args) {
        String name="root";
        String pass="";
        String url="jdbc:mysql://localhost:3306/lab_java";
        String sql="Create table registration_form (id int," +
                "name varchar(30)," +
                "username varchar(40)," +
                "email varchar(50)," +
                "address varchar(40)," +
                "phone varchar(10)," +
                "password varchar(40))";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection(url,name,pass);
            Statement st=con.createStatement();
            st.executeUpdate(sql);
            System.out.println("Registration form creation success");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}