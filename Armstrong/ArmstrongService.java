import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ArmstrongService extends Remote {
    boolean isArmstrong(int num) throws RemoteException;
}
