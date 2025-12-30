import java.rmi.Naming;
import java.util.Scanner;

public class PrimeClient {
    public static void main(String[] args) {
        try {
            PrimeInterface obj =
                    (PrimeInterface) Naming.lookup("rmi://localhost/PrimeService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            System.out.println("Result: " + obj.checkPrime(n));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
