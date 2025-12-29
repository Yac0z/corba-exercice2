import CosEvents.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;

/**
 * CORBA Implementation of PullConsumer interface
 * This is the consumer of events in PULL mode
 */
public class PullConsumerImpl extends PullConsumerPOA {
 private Synchronized_String sharedMessage;

 /**
  * Constructor
  * 
  * @param shared The shared message container
  */
 public PullConsumerImpl(Synchronized_String shared) {
  this.sharedMessage = shared;
 }

 /**
  * Disconnect the pull consumer
  */
 @Override
 public void disconnect_pull_consumer() {
  System.out.println("[CORBA Consumer] Disconnected");
 }

 /**
  * Start consuming events from the supplier
  * 
  * @param supplier The PullSupplier to pull events from
  */
 public void startConsuming(PullSupplier supplier) {
  try {
   for (int i = 0; i < 5; i++) {
    // Pull an event from the supplier
    org.omg.CORBA.StringHolder messageHolder = new org.omg.CORBA.StringHolder();
    supplier.pull(messageHolder);

    String receivedMessage = messageHolder.value;
    System.out.println("[CORBA Consumer] Received: " + receivedMessage);

    // Wait before pulling the next event
    Thread.sleep(1000);
   }
  } catch (Exception e) {
   System.err.println("[CORBA Consumer] Error: " + e.getMessage());
   e.printStackTrace();
  }
 }
}
