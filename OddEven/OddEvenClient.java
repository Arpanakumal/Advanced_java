// Client.java
import java.rmi.Naming;
import java.util.Scanner;

public class OddEvenClient {
    public static void main(String[] args) {
        try {
            OddEven obj = (OddEven) Naming.lookup("rmi://localhost:1099/oddEvenService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            String result = obj.check(n);
            System.out.println("The number " + n + " is " + result);

        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}
