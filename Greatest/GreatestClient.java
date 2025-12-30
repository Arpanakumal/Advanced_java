import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class GreatestClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            GreatestService service = (GreatestService) registry.lookup("GreatestService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            System.out.print("Enter second number: ");
            int b = sc.nextInt();
            System.out.print("Enter third number: ");
            int c = sc.nextInt();
            sc.close();

            int greatest = service.findGreatest(a, b, c);
            System.out.println("Greatest number is: " + greatest);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
