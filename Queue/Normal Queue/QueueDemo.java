import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {

        // Queue is an interface, so we use a class that implements it (LinkedList)
        Queue<String> queue = new LinkedList<>();

        // ---------- 1) offer(E e) : add to the END of the queue ----------
        System.out.println("=== offer() ===");
        System.out.println("offer(Ali)   -> " + queue.offer("Ali"));
        System.out.println("offer(Sara)  -> " + queue.offer("Sara"));
        System.out.println("offer(Omar)  -> " + queue.offer("Omar"));
        System.out.println("Queue now: " + queue);

        // ---------- 2) peek() : look at the HEAD without removing ----------
        System.out.println("\n=== peek() ===");
        System.out.println("peek() -> " + queue.peek());
        System.out.println("Queue after peek: " + queue + "  (nothing removed)");

        // ---------- 3) poll() : remove and return the HEAD ----------
        System.out.println("\n=== poll() ===");
        System.out.println("poll() -> " + queue.poll());
        System.out.println("Queue after poll: " + queue);

        // ---------- Extra: FIFO order, size, isEmpty ----------
        System.out.println("\n=== Draining the queue (FIFO order) ===");
        while (!queue.isEmpty()) {
            System.out.println("Serving: " + queue.poll());
        }
        System.out.println("Size now: " + queue.size());

        // ---------- Empty queue behavior ----------
        System.out.println("\n=== Empty queue ===");
        System.out.println("poll() on empty -> " + queue.poll());
        System.out.println("peek() on empty -> " + queue.peek());
    }
}
