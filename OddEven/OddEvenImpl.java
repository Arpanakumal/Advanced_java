// OddEvenImpl.java
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class OddEvenImpl extends UnicastRemoteObject implements OddEven {

    public OddEvenImpl() throws RemoteException {
        super();
    }

    public String check(int n) throws RemoteException {
        if (n % 2 == 0)
            return "Even";
        else
            return "Odd";
    }
}
