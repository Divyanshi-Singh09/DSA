
import java.util.*;

class Solution {

    public int minimumPairRemoval(int[] nums) {

        List<Integer> arr = new ArrayList<>();

        // Copy array into ArrayList
        for (int num : nums) {
            arr.add(num);
        }

        int operations = 0;

        // Repeat until array becomes sorted
        while (!isNonDecreasing(arr)) {

            int minSum = Integer.MAX_VALUE;
            int index = 0;

            // Find adjacent pair with minimum sum
            for (int i = 0; i < arr.size() - 1; i++) {

                int sum = arr.get(i) + arr.get(i + 1);

                if (sum < minSum) {
                    minSum = sum;
                    index = i;
                }
            }

            // Merge the selected pair
            arr.set(index, minSum);

            // Remove the second element
            arr.remove(index + 1);

            operations++;
        }

        return operations;
    }

    // Check whether array is non-decreasing
    private boolean isNonDecreasing(List<Integer> arr) {

        for (int i = 1; i < arr.size(); i++) {

            if (arr.get(i) < arr.get(i - 1)) {
                return false;
            }
        }

        return true;
    }
}
