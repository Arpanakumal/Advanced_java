import java.rmi.Naming;

public class PrimeServer {
    public static void main(String[] args) {
        try {
            PrimeInterface obj = new PrimeImpl();
            Naming.rebind("PrimeService", obj);
            System.out.println("Prime Server Ready");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
