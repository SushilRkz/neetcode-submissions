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
    Map<Node, Node> storeMap = new HashMap<>();

    public Node copyRandomList(Node head) {
        if (head == null) {
            return head;
        }

        if (storeMap.containsKey(head)) {
            return storeMap.get(head);
        }
        Node newNode = new Node(head.val);
        storeMap.put(head, newNode);
        newNode.next = copyRandomList(head.next);
        newNode.random = storeMap.get(head.random);
        return newNode;
    }
}
