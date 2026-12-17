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
        ListNode c1 = l1;
        ListNode c2 = l2;
        ListNode r1 = new ListNode(-1);
        ListNode head = r1;
        int carryover = 0;

        while(c1 != null || c2 != null || carryover != 0){
            int sum = (c1 != null ? c1.val : 0) + (c2 != null ? c2.val : 0) + carryover;
            carryover = sum/10;
            sum = sum%10;
            r1.next = new ListNode(sum);
            r1 = r1.next;
            if(c1 != null) {
                c1 = c1.next;
            }
            if(c2 != null) {
                c2 = c2.next;
            }
        }
        return head.next;
    }
}
