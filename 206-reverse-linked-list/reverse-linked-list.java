
class Solution {
    public ListNode reverseList(ListNode head) {

        // Base case
        if (head == null || head.next == null) {
            return head;
        }

        // Reverse the remaining list
        ListNode newHead = reverseList(head.next);

        // Reverse the current connection
        head.next.next = head;

        // Break the old connection
        head.next = null;

        return newHead;
    }
}
