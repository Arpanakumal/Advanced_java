// OddEven.java
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface OddEven extends Remote {
    String check(int n) throws RemoteException;
}
