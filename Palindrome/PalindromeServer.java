import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class PalindromeServer {
    public static void main(String[] args) {
        try {
            PalindromeService service = new PalindromeServiceImpl();
            Registry registry = LocateRegistry.getRegistry(1099); // or use getRegistry() if rmiregistry is started manually
            registry.bind("PalindromeService", service);
            System.out.println("Server ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
