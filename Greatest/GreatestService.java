import java.rmi.Remote;
import java.rmi.RemoteException;

public interface GreatestService extends Remote {
    int findGreatest(int a, int b, int c) throws RemoteException;
}
