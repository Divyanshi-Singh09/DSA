
import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> stack = new Stack<>();

        for (int asteroid : asteroids) {

            boolean destroyed = false;

            // Collision condition
            while (!stack.isEmpty()
                    && stack.peek() > 0
                    && asteroid < 0) {

                // Previous asteroid is smaller
                if (stack.peek() < -asteroid) {
                    stack.pop();
                }

                // Both asteroids have equal size
                else if (stack.peek() == -asteroid) {
                    stack.pop();
                    destroyed = true;
                    break;
                }

                // Current asteroid is smaller
                else {
                    destroyed = true;
                    break;
                }
            }

            // Push only if current asteroid survives
            if (!destroyed) {
                stack.push(asteroid);
            }
        }

        // Convert stack into array
        int[] result = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            result[i] = stack.get(i);
        }

        return result;
    }
}
