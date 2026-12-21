
import java.util.*;

class RecentCounter {

    Queue<Integer> queue;

    public RecentCounter() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {

        // Add the current request
        queue.offer(t);

        // Remove requests outside the 3000 ms window
        while (!queue.isEmpty() &&
               queue.peek() < t - 3000) {

            queue.poll();
        }

        // Number of recent requests
        return queue.size();
    }
}
