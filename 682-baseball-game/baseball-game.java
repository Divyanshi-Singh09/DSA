
import java.util.Stack;

class Solution {

    public int calPoints(String[] operations) {

        Stack<Integer> stack = new Stack<>();

        for (String op : operations) {

            if (op.equals("C")) {

                stack.pop();

            } else if (op.equals("D")) {

                int score = 2 * stack.peek();

                stack.push(score);

            } else if (op.equals("+")) {

                int last = stack.pop();

                int secondLast = stack.peek();

                stack.push(last);

                stack.push(last + secondLast);

            } else {

                stack.push(Integer.parseInt(op));
            }
        }

        int sum = 0;

        while (!stack.isEmpty()) {

            sum += stack.pop();
        }

        return sum;
    }
}
