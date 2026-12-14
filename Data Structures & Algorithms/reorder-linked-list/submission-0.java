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
    public void reorderList(ListNode head) {
        List<ListNode> arrList = new ArrayList<>();
        ListNode temp = head;
        while (temp != null) {
            arrList.add(temp);
            temp = temp.next;
        }
        int i = 1;
        int j = arrList.size() - 1;
        int pointer = 1;
        ListNode res = head;
        while (pointer < arrList.size()) {
            if (j < 0 || i >= arrList.size()) {
                break;
            }

            if (pointer % 2 == 1) {
                res.next = arrList.get(j--);
            } else {
                res.next = arrList.get(i++);
            }

            res = res.next;
            pointer++;
        }

        res.next = null;
    }
}
