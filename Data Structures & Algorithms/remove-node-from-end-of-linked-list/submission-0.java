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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = 0;
        ListNode temp = head;
        while (temp!=null) {
            temp=temp.next;
            size++;
        }
        if (size == 0) {
            return head;
        }
        temp = head;
        int index = size - n;
        ListNode prev = null;
        if (index == 0) {
            return head.next;
        } else  {
            int pointer = 0;
            while (temp!=null && pointer!=index) {
                pointer++;
                prev = temp;
                temp = temp.next;
            }
            prev.next = temp.next;
            return head;
        }
    }
}
