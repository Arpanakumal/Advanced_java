import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            // Create registry programmatically on port 1099
            LocateRegistry.createRegistry(1099);

            Sum sumObj = new SumImpl();
            Naming.rebind("rmi://localhost:1099/sumService", sumObj);

            System.out.println("Server is ready...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
        }
    }
}
