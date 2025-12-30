// Client.java
import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Sum sumObj = (Sum) Naming.lookup("rmi://localhost:1099/sumService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter number 1: ");
            int a = sc.nextInt();
            System.out.print("Enter number 2: ");
            int b = sc.nextInt();
            System.out.print("Enter number 3: ");
            int c = sc.nextInt();

            int result = sumObj.add(a, b, c);
            System.out.println("Sum = " + result);

        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}
