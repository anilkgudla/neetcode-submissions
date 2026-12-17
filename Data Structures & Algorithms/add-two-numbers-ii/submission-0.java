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
    ListNode resulthead;

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return reverseList(addNumbers(reverseList(l1), reverseList(l2)));
    }

    ListNode addNumbers(ListNode l1, ListNode l2){
        ListNode l3 = new ListNode(-1);
        ListNode resulthead = l3;
        ListNode c1 = l1;
        ListNode c2 = l2;
        int carryover = 0;
        
        while(c1 != null || c2 != null || carryover > 0){
            int sum = (c1 != null ? c1.val : 0) + (c2 != null ? c2.val : 0) + carryover;
            int remainder = sum%10;
            carryover = sum/10;
            ListNode n = new ListNode(remainder);
            l3.next = n;
            l3 = l3.next;
            if(c1 != null){
                c1 = c1.next;
            }
            if(c2 != null){
                c2 = c2.next;
            }
        }
        return resulthead.next;
    }

    ListNode reverseList(ListNode node){
        ListNode prev = null;
        ListNode curr = node;
        ListNode next = null;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}