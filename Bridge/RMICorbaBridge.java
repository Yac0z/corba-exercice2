import CosEvents.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * RMI-CORBA Bridge for PullSupplier
 * 
 * This bridge acts as:
 * 1. An RMI SERVER - exposing RMI interface to RMI clients
 * 2. A CORBA CLIENT - connecting to the CORBA supplier
 * 
 * Architecture:
 * RMI Client -> RMI Bridge (this class) -> CORBA Supplier
 * 
 * The bridge translates RMI calls to CORBA invocations
 */
public class RMICorbaBridge extends UnicastRemoteObject implements RMIPullSupplier {
 private PullSupplier corbaSupplier; // Reference to the CORBA supplier

 /**
  * Constructor - Connects to the CORBA supplier
  * 
  * @param args Command line arguments for ORB initialization
  * @throws RemoteException if RMI export fails
  */
 public RMICorbaBridge(String[] args) throws RemoteException {
  super();
  connectToCORBASupplier(args);
 }

 /**
  * Connect to the CORBA Event Supplier
  * 
  * @param args Command line arguments for ORB initialization
  */
 private void connectToCORBASupplier(String[] args) {
  try {
   // Initialize ORB for CORBA communication
   ORB orb = ORB.init(args, null);

   // Get reference to CORBA Naming Service
   org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
   NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

   // Resolve the CORBA EventSupplier
   corbaSupplier = PullSupplierHelper.narrow(
     ncRef.resolve_str("EventSupplier"));

   System.out.println("[Bridge] Connected to CORBA Event Supplier");

  } catch (Exception e) {
   System.err.println("[Bridge] Error connecting to CORBA Supplier: " + e.getMessage());
   e.printStackTrace();
  }
 }

 /**
  * Pull an event - RMI interface method
  * This method is called by RMI clients
  * It translates the call to CORBA and retrieves the event from CORBA supplier
  * 
  * @return The event message from CORBA supplier
  * @throws RemoteException if RMI communication fails
  */
 @Override
 public String pull() throws RemoteException {
  try {
   // Create a StringHolder for the CORBA inout parameter
   org.omg.CORBA.StringHolder messageHolder = new org.omg.CORBA.StringHolder();

   // Call the CORBA supplier's pull method
   corbaSupplier.pull(messageHolder);

   String message = messageHolder.value;
   System.out.println("[Bridge] Forwarded event from CORBA to RMI: " + message);

   // Return the message to the RMI client
   return message;

  } catch (Exception e) {
   System.err.println("[Bridge] Error pulling from CORBA: " + e.getMessage());
   throw new RemoteException("Bridge error", e);
  }
 }

 /**
  * Disconnect the pull supplier
  * 
  * @throws RemoteException if RMI communication fails
  */
 @Override
 public void disconnect_pull_supplier() throws RemoteException {
  try {
   if (corbaSupplier != null) {
    corbaSupplier.disconnect_pull_supplier();
    System.out.println("[Bridge] Disconnected from CORBA Supplier");
   }
  } catch (Exception e) {
   System.err.println("[Bridge] Error disconnecting: " + e.getMessage());
   throw new RemoteException("Bridge disconnect error", e);
  }
 }

 /**
  * Main method - Starts the RMI-CORBA Bridge
  * 
  * @param args Command line arguments
  */
 public static void main(String[] args) {
  try {
   // Create the bridge (RMI server + CORBA client)
   RMICorbaBridge bridge = new RMICorbaBridge(args);

   // Create or get the RMI registry
   Registry registry;
   try {
    registry = LocateRegistry.createRegistry(1099);
    System.out.println("[Bridge] RMI Registry created on port 1099");
   } catch (Exception e) {
    registry = LocateRegistry.getRegistry(1099);
    System.out.println("[Bridge] Using existing RMI Registry on port 1099");
   }

   // Register the bridge in the RMI registry
   registry.rebind("RMIEventSupplier", bridge);

   System.out.println("=================================================");
   System.out.println("RMI-CORBA Bridge started successfully");
   System.out.println("Bridge acts as:");
   System.out.println("  - RMI Server (for RMI clients)");
   System.out.println("  - CORBA Client (to CORBA supplier)");
   System.out.println("Registered in RMI Registry as 'RMIEventSupplier'");
   System.out.println("=================================================");
   System.out.println("Bridge is ready to forward events...");

  } catch (Exception e) {
   System.err.println("Bridge Error: " + e.getMessage());
   e.printStackTrace();
  }
 }
}
