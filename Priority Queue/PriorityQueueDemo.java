import java.util.*;
import java.util.concurrent.PriorityBlockingQueue;

/**
 * Demonstrates the features of java.util.PriorityQueue
 * (based on the "Priority Queue" lecture slides).
 *
 * Compile: javac PriorityQueueDemo.java
 * Run:     java PriorityQueueDemo
 */
public class PriorityQueueDemo {

    // A custom class used to show a custom Comparator (Task Scheduler example)
    static class Task {
        String name;
        int urgency; // higher number = more urgent

        Task(String name, int urgency) {
            this.name = name;
            this.urgency = urgency;
        }

        @Override
        public String toString() {
            return name + "(urgency=" + urgency + ")";
        }
    }

    public static void main(String[] args) {
        feature1_PriorityNotInsertionOrder();
        feature2_NaturalOrderingMinHeap();
        feature3_DuplicatesAllowed();
        feature4_NullNotAllowed();
        feature5_MaxHeapWithReverseOrder();
        feature6_CustomComparator();
        feature7_TaskSchedulerExample();
        feature8_NoDirectPriorityUpdate();
        feature9_ComplexityOperations();
        feature10_ThreadSafety();
        feature11_TreeSetForSortedView();
    }

    // ------------------------------------------------------------------
    // 1) Ordering: based on priority, NOT insertion order (not purely FIFO)
    // ------------------------------------------------------------------
    static void feature1_PriorityNotInsertionOrder() {
        printTitle("1) Ordering: priority, not insertion order (not purely FIFO)");

        Queue<String> fifo = new LinkedList<>();
        PriorityQueue<String> pq = new PriorityQueue<>();

        // Inserted in the order: C, A, B
        for (String s : new String[]{"C", "A", "B"}) {
            fifo.add(s);
            pq.add(s);
        }

        System.out.print("LinkedList (FIFO) removal order : ");
        while (!fifo.isEmpty()) System.out.print(fifo.poll() + " ");

        System.out.print("\nPriorityQueue removal order     : ");
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");
        System.out.println("\n-> Inserted C, A, B but PriorityQueue returns A, B, C.\n");
    }

    // ------------------------------------------------------------------
    // 2) Natural ordering (numbers ascending) -> default is a MIN-HEAP
    // ------------------------------------------------------------------
    static void feature2_NaturalOrderingMinHeap() {
        printTitle("2) Natural ordering -> default PriorityQueue is a Min-Heap");

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] numbers = {50, 30, 20, 15, 10, 8, 16};
        for (int n : numbers) pq.add(n);

        System.out.println("Inserted        : [50, 30, 20, 15, 10, 8, 16]");
        System.out.println("peek() (root)   : " + pq.peek() + "   <- smallest element is at the top");
        System.out.println("Printing the queue directly shows the internal heap array,");
        System.out.println("NOT a fully sorted list: " + pq);

        System.out.print("Removing with poll() gives ascending order: ");
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");
        System.out.println("\n");
    }

    // ------------------------------------------------------------------
    // 3) Duplicate elements: Allowed
    // ------------------------------------------------------------------
    static void feature3_DuplicatesAllowed() {
        printTitle("3) Duplicate elements: Allowed");

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(5);
        pq.add(5);
        pq.add(1);
        pq.add(1);

        System.out.println("Added 5, 5, 1, 1  -> size = " + pq.size());
        System.out.print("Removal order: ");
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");
        System.out.println("\n");
    }

    // ------------------------------------------------------------------
    // 4) Null elements: Not allowed (throws NullPointerException)
    // ------------------------------------------------------------------
    static void feature4_NullNotAllowed() {
        printTitle("4) Null elements: NOT allowed (NullPointerException)");

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        try {
            pq.add(null);
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException when adding null.\n");
        }
    }

    // ------------------------------------------------------------------
    // 5) Max-Heap: use Collections.reverseOrder()
    //    Numbers: 50, 30, 20, 15, 10, 8, 16
    // ------------------------------------------------------------------
    static void feature5_MaxHeapWithReverseOrder() {
        printTitle("5) Max-Heap using Collections.reverseOrder()");

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int[] numbers = {50, 30, 20, 15, 10, 8, 16};
        for (int n : numbers) maxHeap.add(n);

        System.out.println("Root (peek) : " + maxHeap.peek() + "   <- biggest value is the root");
        System.out.println("Heap array  : " + maxHeap);
        System.out.println("Tree view   :");
        printHeapTree(maxHeap);

        System.out.print("Removal order (highest priority first): ");
        while (!maxHeap.isEmpty()) System.out.print(maxHeap.poll() + " ");
        System.out.println("\n");
    }

    // ------------------------------------------------------------------
    // 6) Custom Comparator (several ways)
    // ------------------------------------------------------------------
    static void feature6_CustomComparator() {
        printTitle("6) Custom Comparator");

        // a) Sort strings by length
        PriorityQueue<String> byLength = new PriorityQueue<>(Comparator.comparingInt(String::length));
        byLength.addAll(Arrays.asList("banana", "kiwi", "apple", "fig"));

        System.out.print("Strings ordered by length: ");
        while (!byLength.isEmpty()) System.out.print(byLength.poll() + " ");

        // b) Max-heap using a lambda instead of Collections.reverseOrder()
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        maxHeap.addAll(Arrays.asList(3, 9, 1, 7));

        System.out.print("\nMax-heap using lambda (b - a): ");
        while (!maxHeap.isEmpty()) System.out.print(maxHeap.poll() + " ");
        System.out.println("\n");
    }

    // ------------------------------------------------------------------
    // 7) Use case: Task scheduler / hospital emergency room
    //    "Run the most urgent task first"
    // ------------------------------------------------------------------
    static void feature7_TaskSchedulerExample() {
        printTitle("7) Use case: Task scheduler (most urgent first)");

        PriorityQueue<Task> scheduler =
                new PriorityQueue<>((t1, t2) -> Integer.compare(t2.urgency, t1.urgency));

        scheduler.add(new Task("Send email", 2));
        scheduler.add(new Task("Fix server crash", 10));
        scheduler.add(new Task("Backup database", 5));
        scheduler.add(new Task("Update wallpaper", 1));

        while (!scheduler.isEmpty()) {
            System.out.println("Running: " + scheduler.poll());
        }
        System.out.println();
    }

    // ------------------------------------------------------------------
    // 8) When NOT to use it: no direct priority update.
    //    You must remove and re-insert.
    // ------------------------------------------------------------------
    static void feature8_NoDirectPriorityUpdate() {
        printTitle("8) Changing priority: remove and re-insert");

        PriorityQueue<Task> pq =
                new PriorityQueue<>((t1, t2) -> Integer.compare(t2.urgency, t1.urgency));

        Task email = new Task("Send email", 2);
        pq.add(email);
        pq.add(new Task("Backup database", 5));

        System.out.println("Top before change : " + pq.peek());

        // Wrong way: changing the field does NOT re-order the heap
        email.urgency = 99;
        System.out.println("After email.urgency = 99 (no re-insert) top is still: " + pq.peek());

        // Correct way: remove and add again
        pq.remove(email);
        pq.add(email);
        System.out.println("After remove + re-insert, top is now      : " + pq.peek() + "\n");
    }

    // ------------------------------------------------------------------
    // 9) Time complexity: insert O(log n), remove O(log n), peek O(1)
    // ------------------------------------------------------------------
    static void feature9_ComplexityOperations() {
        printTitle("9) Main operations and their time complexity");

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.add(10);   // Insert      : O(log n)
        maxHeap.offer(40); // Insert      : O(log n)
        maxHeap.add(25);

        System.out.println("peek()  -> " + maxHeap.peek() + "   [Peek Max   : O(1)]");
        System.out.println("poll()  -> " + maxHeap.poll() + "   [Remove Max : O(log n)]");
        System.out.println("size()  -> " + maxHeap.size());
        System.out.println("contains(10) -> " + maxHeap.contains(10) + "   [O(n) - linear search]\n");
    }

    // ------------------------------------------------------------------
    // 10) Thread safety: PriorityQueue is NOT synchronized.
    //     Use PriorityBlockingQueue for multithreading.
    // ------------------------------------------------------------------
    static void feature10_ThreadSafety() {
        printTitle("10) Thread safety: PriorityBlockingQueue");

        PriorityBlockingQueue<Integer> safeQueue = new PriorityBlockingQueue<>();
        safeQueue.add(30);
        safeQueue.add(10);
        safeQueue.add(20);

        System.out.print("PriorityBlockingQueue removal order: ");
        while (!safeQueue.isEmpty()) System.out.print(safeQueue.poll() + " ");
        System.out.println("\n(PriorityQueue itself is NOT safe for multithreading by default.)\n");
    }

    // ------------------------------------------------------------------
    // 11) When you need a constant sorted view -> use TreeSet / TreeMap
    // ------------------------------------------------------------------
    static void feature11_TreeSetForSortedView() {
        printTitle("11) Need a sorted view of ALL elements? Use TreeSet");

        List<Integer> data = Arrays.asList(50, 30, 20, 15, 10, 8, 16);

        PriorityQueue<Integer> pq = new PriorityQueue<>(data);
        TreeSet<Integer> set = new TreeSet<>(data);

        System.out.println("PriorityQueue printed : " + pq + "  (heap order, not sorted)");
        System.out.println("TreeSet printed       : " + set + "  (always sorted)");
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------
    static void printTitle(String title) {
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }

    // Prints the heap array level by level as a binary tree
    static void printHeapTree(PriorityQueue<Integer> pq) {
        Object[] arr = pq.toArray(); // internal array order = heap order
        int level = 0, index = 0;
        while (index < arr.length) {
            int count = 1 << level;
            StringBuilder sb = new StringBuilder("  Level " + level + ": ");
            for (int i = 0; i < count && index < arr.length; i++, index++) {
                sb.append(arr[index]).append("  ");
            }
            System.out.println(sb);
            level++;
        }
    }
}
