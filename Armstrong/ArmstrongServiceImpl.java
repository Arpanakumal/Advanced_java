import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class ArmstrongServiceImpl extends UnicastRemoteObject implements ArmstrongService {
    protected ArmstrongServiceImpl() throws RemoteException {
        super();
    }

    public boolean isArmstrong(int num) throws RemoteException {
        int originalNum = num;
        int sum = 0;
        int digits = String.valueOf(num).length();

        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }

        return sum == originalNum;
    }
}
