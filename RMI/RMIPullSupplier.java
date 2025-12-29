import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * RMI Interface for PullSupplier
 * This interface corresponds to the CORBA PullSupplier interface
 * 
 * Note: CORBA supports 'inout' parameters, but Java RMI does NOT have direct
 * support
 * for inout or out parameters. In RMI, we must use:
 * - Return values for output
 * - Mutable objects (like arrays or holder classes) to simulate inout behavior
 * 
 * For this interface, we return the message directly instead of using inout
 * parameter
 */
public interface RMIPullSupplier extends Remote {
 /**
  * Pull an event from the supplier
  * 
  * @return The event message
  * @throws RemoteException if a communication error occurs
  */
 String pull() throws RemoteException;

 /**
  * Disconnect the pull supplier
  * 
  * @throws RemoteException if a communication error occurs
  */
 void disconnect_pull_supplier() throws RemoteException;
}
