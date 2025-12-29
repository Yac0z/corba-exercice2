import CosEvents.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;

/**
 * CORBA Event Supplier Server (Producer)
 * This server produces events in PULL mode
 */
public class Supplier {
 public static void main(String[] args) {
  try {
   // Initialize ORB
   ORB orb = ORB.init(args, null);

   // Get reference to RootPOA
   org.omg.CORBA.Object poaRef = orb.resolve_initial_references("RootPOA");
   POA rootpoa = POAHelper.narrow(poaRef);
   rootpoa.the_POAManager().activate();

   // Create shared message container
   Synchronized_String sharedMessage = new Synchronized_String();

   // Create PullSupplier implementation
   PullSupplierImpl supplierImpl = new PullSupplierImpl(sharedMessage);

   // Activate the supplier object
   org.omg.CORBA.Object ref = rootpoa.servant_to_reference(supplierImpl);
   PullSupplier supplierRef = PullSupplierHelper.narrow(ref);

   // Register with Naming Service
   org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
   NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
   ncRef.rebind(ncRef.to_name("EventSupplier"), supplierRef);

   System.out.println("=================================================");
   System.out.println("CORBA Event Supplier (Producer) started");
   System.out.println("Mode: PULL (Consumer pulls events from Supplier)");
   System.out.println("Registered in Naming Service as 'EventSupplier'");
   System.out.println("=================================================");

   // Start ORB in a separate thread
   Orb_Run orbThread = new Orb_Run(orb);
   orbThread.start();

   System.out.println("Supplier is ready to provide events...");

  } catch (Exception e) {
   System.err.println("Supplier Error: " + e.getMessage());
   e.printStackTrace();
  }
 }
}
