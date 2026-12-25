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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));
        for (var i : lists) {
            while (i != null) {
                priorityQueue.add(i);
                i = i.next;
            }
        }

        if (priorityQueue.isEmpty()) {
            return null;
        }

        ListNode result = new ListNode();
        ListNode pointer = result;
        while (!priorityQueue.isEmpty()) {
            pointer.val = priorityQueue.poll().val;
            if (!priorityQueue.isEmpty()) {
                pointer.next = new ListNode();
                pointer = pointer.next;
            }
        }

        return result;
    }
}
