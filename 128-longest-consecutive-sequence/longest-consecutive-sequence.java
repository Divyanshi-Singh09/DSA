import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();

        // Step 1: Add all elements into HashSet
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        // Step 2: Traverse the HashSet
        for (int num : set) {

            // Step 3: Check whether num is starting point
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                // Step 4: Find consecutive numbers
                while (set.contains(currentNum + 1)) {

                    currentNum++;
                    count++;
                }

                // Step 5: Update maximum length
                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}