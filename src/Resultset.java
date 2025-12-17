import java.sql.*;
public class Resultset {
     public static void main(String[] args) {
        String name="root";
        String pass="";
        String url="jdbc:mysql://localhost:3306/lab_java";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection(url,name,pass);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("Select * from students");
            while(rs.next()){
                System.out.println(rs.getInt(1)+" "
                        +rs.getString(2)+" "
                        +rs.getString(3));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}