import CosEvents.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;

/**
 * CORBA Implementation of PullSupplier interface
 * This is the producer of events in PULL mode
 */
public class PullSupplierImpl extends PullSupplierPOA {
 private Synchronized_String sharedMessage;
 private int eventCounter = 0;

 /**
  * Constructor
  * 
  * @param shared The shared message container
  */
 public PullSupplierImpl(Synchronized_String shared) {
  this.sharedMessage = shared;
 }

 /**
  * Pull operation - provides events when requested by consumer
  * 
  * @param message StringHolder to store the message (inout parameter)
  */
 @Override
 public void pull(org.omg.CORBA.StringHolder message) {
  // Generate a new event message
  eventCounter++;
  String eventMsg = "Event #" + eventCounter + " from CORBA Supplier";

  // Store the message in the shared container
  sharedMessage.setMessage(eventMsg);

  // Return the message to the consumer
  message.value = eventMsg;

  System.out.println("[CORBA Supplier] Event produced: " + eventMsg);
 }

 /**
  * Disconnect the pull supplier
  */
 @Override
 public void disconnect_pull_supplier() {
  System.out.println("[CORBA Supplier] Disconnected");
 }
}
