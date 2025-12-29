import CosEvents.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

/**
 * CORBA Event Consumer Client
 * This client consumes events in PULL mode
 */
public class Consumer {
 public static void main(String[] args) {
  try {
   // Initialize ORB
   ORB orb = ORB.init(args, null);

   // Get reference to Naming Service
   org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
   NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

   // Resolve the EventSupplier
   PullSupplier supplier = PullSupplierHelper.narrow(
     ncRef.resolve_str("EventSupplier"));

   System.out.println("=================================================");
   System.out.println("CORBA Event Consumer connected to Supplier");
   System.out.println("Mode: PULL (Consumer pulls events from Supplier)");
   System.out.println("=================================================\n");

   // Create shared message container
   Synchronized_String sharedMessage = new Synchronized_String();

   // Create consumer implementation
   PullConsumerImpl consumerImpl = new PullConsumerImpl(sharedMessage);

   // Start consuming events
   consumerImpl.startConsuming(supplier);

   System.out.println("\n=================================================");
   System.out.println("Consumer finished consuming events");
   System.out.println("=================================================");

  } catch (Exception e) {
   System.err.println("Consumer Error: " + e.getMessage());
   e.printStackTrace();
  }
 }
}
