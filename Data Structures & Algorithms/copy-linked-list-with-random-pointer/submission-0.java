/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        
        Map<Node, Node> nodeMap = new HashMap<>();
        Node current = head;

        while (current != null) {
            Node copy = new Node(current.val);
            nodeMap.put(current, copy);
            current = current.next;
        }

        current = head;

        while (current != null) {
            Node copy = nodeMap.get(current);
            copy.next = nodeMap.get(current.next);
            copy.random = nodeMap.get(current.random);
            current = current.next;
        }

        return nodeMap.get(head);
    }
}
