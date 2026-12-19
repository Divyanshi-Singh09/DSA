
import java.util.*;

class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();

        StringBuilder currentString = new StringBuilder();
        int currentNum = 0;

        for (char ch : s.toCharArray()) {

            // Case 1: Digit
            if (Character.isDigit(ch)) {

                currentNum = currentNum * 10 + (ch - '0');

            }

            // Case 2: Opening bracket
            else if (ch == '[') {

                countStack.push(currentNum);
                stringStack.push(currentString);

                currentNum = 0;
                currentString = new StringBuilder();

            }

            // Case 3: Closing bracket
            else if (ch == ']') {

                int repeatCount = countStack.pop();

                StringBuilder previousString = stringStack.pop();

                for (int i = 0; i < repeatCount; i++) {
                    previousString.append(currentString);
                }

                currentString = previousString;

            }

            // Case 4: Normal character
            else {

                currentString.append(ch);

            }
        }

        return currentString.toString();
    }
}
