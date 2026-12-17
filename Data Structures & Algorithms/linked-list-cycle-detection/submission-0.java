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
    public boolean hasCycle(ListNode head) {
        ListNode singleJumper = head;
        ListNode doubleJumper = head;

        while (doubleJumper != null && doubleJumper.next != null) {
            singleJumper = singleJumper.next;
            doubleJumper = doubleJumper.next.next;

            if (singleJumper == doubleJumper) {
                return true;
            }
        }

        return false;
    }
}
