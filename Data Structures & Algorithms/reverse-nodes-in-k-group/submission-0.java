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
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode groupprev = dummy;
        while(true){
            ListNode curr = groupprev;
            for(int i=0;i<k;i++){
                if(curr.next == null){
                    return dummy.next;
                }
                curr = curr.next;
            }
            ListNode groupnext = curr.next;
            ListNode groupstart = groupprev.next;
            curr.next = null;
            ListNode reversed = reverseList(groupstart);
            groupprev.next = reversed;
            groupstart.next = groupnext;
            groupprev = groupstart;
        }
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
