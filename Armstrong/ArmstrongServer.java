import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ArmstrongServer {
    public static void main(String[] args) {
        try {
            ArmstrongService service = new ArmstrongServiceImpl();
            // Connect to already running RMI registry
            Registry registry = LocateRegistry.getRegistry(1099);
            registry.bind("ArmstrongService", service);
            System.out.println("Server ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
