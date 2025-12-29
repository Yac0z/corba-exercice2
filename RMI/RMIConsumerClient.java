import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * RMI Event Consumer Client (Pure RMI version)
 * This client consumes events using RMI protocol
 */
public class RMIConsumerClient {
 public static void main(String[] args) {
  try {
   // Get the RMI registry
   Registry registry = LocateRegistry.getRegistry("localhost", 1099);

   // Lookup the RMI supplier
   RMIPullSupplier supplier = (RMIPullSupplier) registry.lookup("RMIEventSupplier");

   System.out.println("=================================================");
   System.out.println("RMI Event Consumer connected to Supplier");
   System.out.println("Mode: PULL (Consumer pulls events from Supplier)");
   System.out.println("=================================================\n");

   // Pull and consume events
   for (int i = 0; i < 5; i++) {
    String message = supplier.pull();
    System.out.println("[RMI Consumer] Received: " + message);
    Thread.sleep(1000);
   }

   System.out.println("\n=================================================");
   System.out.println("RMI Consumer finished consuming events");
   System.out.println("=================================================");

  } catch (Exception e) {
   System.err.println("RMI Consumer Client Error: " + e.getMessage());
   e.printStackTrace();
  }
 }
}
