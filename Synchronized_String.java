import org.omg.CORBA.*;

/**
 * Utility class for synchronized string operations
 * This class is used to synchronize access to string messages between threads
 * Concept: Thread-safe container for string messages used in the event service
 */
public class Synchronized_String {
 private String message;
 private boolean available = false;

 /**
  * Constructor
  */
 public Synchronized_String() {
  this.message = "";
 }

 /**
  * Set the message (synchronized)
  * Used by the producer/supplier to store a new message
  * 
  * @param msg The message to store
  */
 public synchronized void setMessage(String msg) {
  while (available) {
   try {
    // Wait if a message is already available (not yet consumed)
    wait();
   } catch (InterruptedException e) {
    Thread.currentThread().interrupt();
   }
  }
  this.message = msg;
  this.available = true;
  // Notify waiting threads that a message is available
  notifyAll();
 }

 /**
  * Get the message (synchronized)
  * Used by the consumer to retrieve the message
  * 
  * @return The stored message
  */
 public synchronized String getMessage() {
  while (!available) {
   try {
    // Wait until a message is available
    wait();
   } catch (InterruptedException e) {
    Thread.currentThread().interrupt();
   }
  }
  this.available = false;
  // Notify waiting threads that message has been consumed
  notifyAll();
  return this.message;
 }

 /**
  * Check if a message is available
  * 
  * @return true if a message is available, false otherwise
  */
 public synchronized boolean isAvailable() {
  return available;
 }
}
