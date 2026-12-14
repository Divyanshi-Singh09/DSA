
class Solution {
    public ListNode swapPairs(ListNode head) {

        // Create dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Previous pointer
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {

            // First and second nodes
            ListNode first = prev.next;
            ListNode second = first.next;

            // Swapping links
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move prev to the end of swapped pair
            prev = first;
        }

        return dummy.next;
    }
}
