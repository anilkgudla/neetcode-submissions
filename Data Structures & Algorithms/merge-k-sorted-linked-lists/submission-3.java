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
        int n = lists.length;
        if(n == 0){
            return null;
        }
        if(n == 1){
            return lists[0];
        }
        if(n == 2){
            return merge2Lists(lists[0], lists[1]);
        }
        int mid = n/2;
        int rem = n - mid;
        int j = 0;
        int k = 0;
        ListNode[] firstlist = new ListNode[mid];
        ListNode[] secondlist = new ListNode[rem];
        for(int i =0;i<n;i++){
            if(i<mid){
                firstlist[j++] = lists[i];
            } else {
                secondlist[k++] = lists[i];
            }
        }
        return merge2Lists(mergeKLists(firstlist), mergeKLists(secondlist));
    }

    ListNode merge2Lists(ListNode first, ListNode second){
        ListNode curr = new ListNode(-1);
        ListNode head = curr;
        while(first != null && second != null){
            if(first.val <= second.val){
                curr.next = first;
                first = first.next;
            } else {
                curr.next = second;
                second = second.next;
            }
            curr = curr.next;
        }
        if(first != null){
            curr.next = first;
        }
        if(second != null){
            curr.next = second;
        }

        return head.next;
    }
}
