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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode newNode = new ListNode(0);
        ListNode tail = newNode;
        List<Integer> arr = new ArrayList<>();
        while (l1!=null || l2!=null) {
            int newVal;
            if (l1==null) {
                newVal = l2.val;
                l2 = l2.next;
            } else if (l2 == null) {
                newVal = l1.val;
                l1 = l1.next;
            } else {
                newVal = l1.val+l2.val;
                l1 = l1.next;
                l2 = l2.next;
            }
            int tempVal = (carry + newVal)%10;
            carry = (carry + newVal)/10;
            tail.next = new ListNode(tempVal);
            tail = tail.next;
        }
        if (carry!=0) {
            tail.next = new ListNode(carry);
        }
        return newNode.next;
    }
}
