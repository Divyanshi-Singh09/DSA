
import java.util.*;

class MyStack {

    Queue<Integer> queue;

    public MyStack() {

        queue = new LinkedList<>();
    }

    // Insert element
    public void push(int x) {

        queue.add(x);

        int size = queue.size();

        // Move previous elements behind new element
        for (int i = 0; i < size - 1; i++) {

            queue.add(queue.remove());
        }
    }

    // Remove top element
    public int pop() {

        return queue.remove();
    }

    // Get top element
    public int top() {

        return queue.peek();
    }

    // Check whether stack is empty
    public boolean empty() {

        return queue.isEmpty();
    }
}
