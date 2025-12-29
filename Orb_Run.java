import org.omg.CORBA.*;

/**
 * Utility class to run the ORB in a separate thread
 * This is needed to start the CORBA server without blocking the main thread
 */
public class Orb_Run extends Thread {
 public ORB orb_;

 /**
  * Constructor
  * 
  * @param o The ORB instance to run
  */
 public Orb_Run(ORB o) {
  orb_ = o;
 }

 /**
  * Run the ORB in a separate thread
  */
 @Override
 public void run() {
  orb_.run();
 }
}
