
public class Solution {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode pA = headA;
        ListNode pB = headB;

        while (pA != pB) {

            // Move pointer A
            if (pA == null) {
                pA = headB;
            } else {
                pA = pA.next;
            }

            // Move pointer B
            if (pB == null) {
                pB = headA;
            } else {
                pB = pB.next;
            }
        }

        return pA;
    }
}
