import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

/**
 * RMI Implementation of PullSupplier (Pure RMI version)
 * This is used for testing pure RMI communication
 */
public class RMIPullSupplierImpl extends UnicastRemoteObject implements RMIPullSupplier {
 private int eventCounter = 0;

 /**
  * Constructor
  * 
  * @throws RemoteException if the remote object cannot be exported
  */
 public RMIPullSupplierImpl() throws RemoteException {
  super();
 }

 /**
  * Pull an event from the supplier
  * 
  * @return The event message
  * @throws RemoteException if a communication error occurs
  */
 @Override
 public String pull() throws RemoteException {
  eventCounter++;
  String eventMsg = "Event #" + eventCounter + " from RMI Supplier";
  System.out.println("[RMI Supplier] Event produced: " + eventMsg);
  return eventMsg;
 }

 /**
  * Disconnect the pull supplier
  * 
  * @throws RemoteException if a communication error occurs
  */
 @Override
 public void disconnect_pull_supplier() throws RemoteException {
  System.out.println("[RMI Supplier] Disconnected");
 }
}
