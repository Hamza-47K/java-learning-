import java.util.EmptyStackException;
import java.util.Stack;

/**
 * StackDemo: demonstrates every method of java.util.Stack.
 *
 * Stack's own 5 methods:  push, pop, peek, empty, search
 * Inherited from Vector:  size, isEmpty, get, contains, indexOf, firstElement,
 *                         lastElement, remove, clear, ...
 */
public class StackDemo {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        // ------------------------------------------------------------
        // 1) empty()  -> true if the stack has no elements. O(1)
        // ------------------------------------------------------------
        System.out.println("=== 1) empty() ===");
        System.out.println("Is stack empty? " + stack.empty());   // true

        // ------------------------------------------------------------
        // 2) push(E item) -> add an item on top of the stack. O(1)
        //    (it also returns the item that was pushed)
        // ------------------------------------------------------------
        System.out.println("\n=== 2) push(E item) ===");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        Integer pushed = stack.push(40);
        System.out.println("push(40) returned: " + pushed);
        System.out.println("Stack after 4 pushes: " + stack);    // [10, 20, 30, 40]
        System.out.println("Is stack empty? " + stack.empty());  // false

        // ------------------------------------------------------------
        // 3) peek() -> look at the top item WITHOUT removing it. O(1)
        // ------------------------------------------------------------
        System.out.println("\n=== 3) peek() ===");
        System.out.println("Top element (peek): " + stack.peek()); // 40
        System.out.println("Stack after peek:   " + stack);        // unchanged

        // ------------------------------------------------------------
        // 4) pop() -> remove AND return the top item. O(1)
        // ------------------------------------------------------------
        System.out.println("\n=== 4) pop() ===");
        int removed = stack.pop();
        System.out.println("Popped element: " + removed);          // 40
        System.out.println("Stack after pop: " + stack);           // [10, 20, 30]

        // ------------------------------------------------------------
        // 5) search(Object o) -> position from the TOP (1-based). O(n)
        //    returns -1 if the item is not found.
        // ------------------------------------------------------------
        System.out.println("\n=== 5) search(Object o) ===");
        System.out.println("search(30) = " + stack.search(30));    // 1  (top)
        System.out.println("search(20) = " + stack.search(20));    // 2
        System.out.println("search(10) = " + stack.search(10));    // 3  (bottom)
        System.out.println("search(99) = " + stack.search(99));    // -1 (not found)

        // ------------------------------------------------------------
        // Note: search() counts from the TOP and starts at 1,
        //       while get(index) counts from the BOTTOM and starts at 0.
        // ------------------------------------------------------------
        System.out.println("\n=== search() vs get() ===");
        System.out.println("get(0)      = " + stack.get(0));       // 10 (bottom)
        System.out.println("search(10)  = " + stack.search(10));   // 3  (from top)

        // ------------------------------------------------------------
        // 6) Exceptions: pop()/peek() on an EMPTY stack
        // ------------------------------------------------------------
        System.out.println("\n=== 6) EmptyStackException ===");
        Stack<String> emptyStack = new Stack<>();
        try {
            emptyStack.pop();
        } catch (EmptyStackException e) {
            System.out.println("pop() on empty stack  -> EmptyStackException");
        }
        try {
            emptyStack.peek();
        } catch (EmptyStackException e) {
            System.out.println("peek() on empty stack -> EmptyStackException");
        }

        // ------------------------------------------------------------
        // 7) Methods inherited from Vector (not pure LIFO!)
        // ------------------------------------------------------------
        System.out.println("\n=== 7) Inherited from Vector ===");
        System.out.println("size()         = " + stack.size());          // 3
        System.out.println("isEmpty()      = " + stack.isEmpty());       // false
        System.out.println("contains(20)   = " + stack.contains(20));    // true
        System.out.println("indexOf(20)    = " + stack.indexOf(20));     // 1
        System.out.println("firstElement() = " + stack.firstElement());  // 10 (bottom)
        System.out.println("lastElement()  = " + stack.lastElement());   // 30 (top)

        // These break the pure LIFO concept (one reason Stack is "outdated"):
        stack.add(1, 99);   // insert in the MIDDLE -> shifts elements, O(n)
        System.out.println("After add(1, 99): " + stack);                // [10, 99, 20, 30]
        stack.remove(Integer.valueOf(99));
        System.out.println("After remove(99): " + stack);                // [10, 20, 30]

        // ------------------------------------------------------------
        // 8) Emptying the stack
        // ------------------------------------------------------------
        System.out.println("\n=== 8) Emptying the stack ===");
        while (!stack.empty()) {
            System.out.println("pop -> " + stack.pop());                 // 30, 20, 10
        }
        System.out.println("Is stack empty? " + stack.empty());          // true

        stack.push(1);
        stack.push(2);
        stack.clear();   // removes everything at once (from Vector)
        System.out.println("After clear(): " + stack + " | empty = " + stack.empty());

        // ------------------------------------------------------------
        // 9) Bonus: the modern replacement -> ArrayDeque
        // ------------------------------------------------------------
        System.out.println("\n=== 9) Modern alternative: ArrayDeque ===");
        java.util.Deque<Integer> deque = new java.util.ArrayDeque<>();
        deque.push(1);
        deque.push(2);
        deque.push(3);
        System.out.println("ArrayDeque after push(1,2,3): " + deque);    // [3, 2, 1]
        System.out.println("peek() = " + deque.peek());                  // 3
        System.out.println("pop()  = " + deque.pop());                   // 3
        System.out.println("isEmpty() = " + deque.isEmpty());            // false
    }
}
