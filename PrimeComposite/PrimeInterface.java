import java.rmi.Remote;
import java.rmi.RemoteException;

public interface PrimeInterface extends Remote {
    String checkPrime(int n) throws RemoteException;
}
