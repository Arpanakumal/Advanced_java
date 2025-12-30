import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ArmstrongClient {
    public static void main(String[] args) {
        try {
            // Connect to RMI registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            ArmstrongService service = (ArmstrongService) registry.lookup("ArmstrongService");

            // Ask user for input
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number to check: ");
            int num = sc.nextInt();
            sc.close();

            // Check Armstrong
            if(service.isArmstrong(num)) {
                System.out.println(num + " is an Armstrong number.");
            } else {
                System.out.println(num + " is not an Armstrong number.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

