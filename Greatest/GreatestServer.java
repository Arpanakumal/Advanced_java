import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class GreatestServer {
    public static void main(String[] args) {
        try {
            GreatestService service = new GreatestServiceImpl();
            Registry registry = LocateRegistry.getRegistry(1099); // or use getRegistry() if rmiregistry is started manually
            registry.bind("GreatestService", service);
            System.out.println("Server ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
