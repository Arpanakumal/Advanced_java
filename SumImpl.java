// SumImpl.java
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class SumImpl extends UnicastRemoteObject implements Sum {

    public SumImpl() throws RemoteException {
        super();
    }

    public int add(int a, int b, int c) throws RemoteException {
        return a + b + c;
    }
}
