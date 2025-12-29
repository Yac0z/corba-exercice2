import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * RMI Event Supplier Server (Pure RMI version)
 * This server provides events using RMI protocol
 */
public class RMISupplierServer {
 public static void main(String[] args) {
  try {
   // Create and export the RMI supplier implementation
   RMIPullSupplierImpl supplier = new RMIPullSupplierImpl();

   // Create or get the RMI registry on port 1099
   Registry registry;
   try {
    registry = LocateRegistry.createRegistry(1099);
    System.out.println("RMI Registry created on port 1099");
   } catch (Exception e) {
    registry = LocateRegistry.getRegistry(1099);
    System.out.println("Using existing RMI Registry on port 1099");
   }

   // Bind the supplier to the registry
   registry.rebind("RMIEventSupplier", supplier);

   System.out.println("=================================================");
   System.out.println("RMI Event Supplier Server started");
   System.out.println("Mode: PULL (Consumer pulls events from Supplier)");
   System.out.println("Registered in RMI Registry as 'RMIEventSupplier'");
   System.out.println("=================================================");
   System.out.println("RMI Supplier is ready to provide events...");

  } catch (Exception e) {
   System.err.println("RMI Supplier Server Error: " + e.getMessage());
   e.printStackTrace();
  }
 }
}
