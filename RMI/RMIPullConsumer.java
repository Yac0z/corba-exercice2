import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * RMI Interface for PullConsumer
 * This interface corresponds to the CORBA PullConsumer interface
 */
public interface RMIPullConsumer extends Remote {
 /**
  * Disconnect the pull consumer
  * 
  * @throws RemoteException if a communication error occurs
  */
 void disconnect_pull_consumer() throws RemoteException;
}
