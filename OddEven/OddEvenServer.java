// Server.java
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class OddEvenServer {
    public static void main(String[] args) {
        try {
            // Create registry programmatically
            LocateRegistry.createRegistry(1099);

            OddEven obj = new OddEvenImpl();
            Naming.rebind("rmi://localhost:1099/oddEvenService", obj);

            System.out.println("Server is ready...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
        }
    }
}
