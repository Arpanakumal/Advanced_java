// Sum.java
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Sum extends Remote {
    int add(int a, int b, int c) throws RemoteException;
}
