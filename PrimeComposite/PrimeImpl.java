import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class PrimeImpl extends UnicastRemoteObject implements PrimeInterface {

    protected PrimeImpl() throws RemoteException {
        super();
    }

    public String checkPrime(int n) throws RemoteException {
        if (n <= 1)
            return "Neither Prime nor Composite";

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return "Composite Number";
        }
        return "Prime Number";
    }
}
