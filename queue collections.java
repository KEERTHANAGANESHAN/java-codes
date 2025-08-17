import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        // Create a Queue using LinkedList
        Queue<String> queue = new LinkedList<>();

        // Check if the queue is empty
        System.out.println("Is the queue empty? " + queue.isEmpty());

        // Add elements to the queue (enqueue)
        queue.add("Apple");
        queue.add("Banana");
        queue.add("Cherry");
        queue.offer("Date"); // Adds element, similar to add()
        System.out.println("Queue after adding elements: " + queue);

        // Peek at the front element
        System.out.println("Front element using peek: " + queue.peek());

        // Remove elements from the queue (dequeue)
        System.out.println("Removed element using remove: " + queue.remove());
        System.out.println("Queue after remove: " + queue);

        // Remove an element with poll()
        System.out.println("Removed element using poll: " + queue.poll());
        System.out.println("Queue after poll: " + queue);

        // Check the size of the queue
        System.out.println("Size of the queue: " + queue.size());

        // Check if the queue contains an element
        System.out.println("Does the queue contain 'Banana'? " + queue.contains("Banana"));
        System.out.println("Does the queue contain 'Mango'? " + queue.contains("Mango"));

        // Add more elements to the queue
        queue.add("Elderberry");
        queue.add("Fig");
        queue.add("Grapes");
        System.out.println("Queue after adding more elements: " + queue);

        // Iterate through the queue
        System.out.println("Iterating through the queue:");
        for (String item : queue) {
            System.out.println(item);
        }

        // Clear the queue
        queue.clear();
        System.out.println("Queue after clearing: " + queue);
        System.out.println("Is the queue empty now? " + queue.isEmpty());
    }
}
