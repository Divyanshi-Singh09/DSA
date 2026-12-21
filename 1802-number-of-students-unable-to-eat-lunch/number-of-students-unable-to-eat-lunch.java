
import java.util.*;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> queue = new LinkedList<>();

        // Add all students to the queue
        for (int student : students) {
            queue.offer(student);
        }

        int i = 0;
        int unable = 0;

        while (!queue.isEmpty() && unable < queue.size()) {

            int student = queue.poll();

            if (student == sandwiches[i]) {

                // Student gets the sandwich
                i++;

                // Reset unsuccessful attempts
                unable = 0;

            } else {

                // Student moves to the back
                queue.offer(student);

                unable++;
            }
        }

        return queue.size();
    }
}
