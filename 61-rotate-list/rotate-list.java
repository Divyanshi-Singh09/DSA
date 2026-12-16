
class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        // Edge cases
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Step 1: Find length and tail
        int length = 1;
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // Step 2: Reduce unnecessary rotations
        k = k % length;

        // No rotation required
        if (k == 0) {
            return head;
        }

        // Step 3: Make circular linked list
        tail.next = head;

        // Step 4: Find new tail
        int stepsToNewTail = length - k - 1;

        ListNode newTail = head;

        for (int i = 0; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }

        // Step 5: Find new head
        ListNode newHead = newTail.next;

        // Step 6: Break circular connection
        newTail.next = null;

        return newHead;
    }
}
