/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head); // Add dummy at the start of head
        ListNode groupPrevious = dummy;

        while (true) {
            ListNode kthNode = getKth(groupPrevious, k);
            if (kthNode == null) {
                break;
            }
            ListNode groupNext = kthNode.next;

            ListNode previous = kthNode.next;
            ListNode current = groupPrevious.next;
            ListNode temp = null;

            while (current != groupNext) {
                temp = current.next;
                current.next = previous;
                previous = current;
                current = temp;
            }

            temp = groupPrevious.next;
            groupPrevious.next = kthNode;
            groupPrevious = temp;
        }

        return dummy.next;

    }

    private ListNode getKth(ListNode head, int k) {
        ListNode result = head;
        int counter = 0;
        while (counter != k && result != null) {
            result = result.next;
            counter++;
        }

        return result;
    }
}
