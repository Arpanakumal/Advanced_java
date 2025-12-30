import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class PalindromeServiceImpl extends UnicastRemoteObject implements PalindromeService {
    protected PalindromeServiceImpl() throws RemoteException {
        super();
    }

    public boolean isPalindrome(int num) throws RemoteException {
        int originalNum = num;
        int reverse = 0;

        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num /= 10;
        }

        return originalNum == reverse;
    }
}
