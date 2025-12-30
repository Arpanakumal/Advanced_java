import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class GreatestServiceImpl extends UnicastRemoteObject implements GreatestService {
    protected GreatestServiceImpl() throws RemoteException {
        super();
    }

    public int findGreatest(int a, int b, int c) throws RemoteException {
        int greatest = a;
        if(b > greatest) greatest = b;
        if(c > greatest) greatest = c;
        return greatest;
    }
}
