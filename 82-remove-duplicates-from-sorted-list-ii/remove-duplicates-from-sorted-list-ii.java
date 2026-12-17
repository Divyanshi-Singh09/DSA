
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) {
 *         this.val = val;
 *     }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */

class Solution {

    public ListNode deleteDuplicates(ListNode head) {

        // Create dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode current = head;

        while (current != null) {

            // Check if duplicate group exists
            if (current.next != null &&
                current.val == current.next.val) {

                // Skip all nodes having same value
                while (current.next != null &&
                       current.val == current.next.val) {

                    current = current.next;
                }

                // Remove the entire duplicate group
                prev.next = current.next;

            } else {

                // Current node is unique
                prev = prev.next;
            }

            // Move current forward
            current = current.next;
        }

        return dummy.next;
    }
}
