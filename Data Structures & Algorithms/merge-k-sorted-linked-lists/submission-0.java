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
        if(n>2){
            int mid = n/2;
            ListNode[] firstList = new ListNode[mid];
            ListNode[] secondList = new ListNode[n-mid];
            int j = 0;
            int k = 0;
            for(int i =0;i<n;i++){
                if(i<n/2){
                    firstList[j++] = lists[i];
                } else {
                    secondList[k++] = lists[i];
                }  
            }
            ListNode first = mergeKLists(firstList);
            ListNode second = mergeKLists(secondList);
            return merge2Lists(first, second);
        }
        if(n == 2){
            ListNode first = lists[0];
            ListNode second = lists[1];
            return merge2Lists(first, second);
        }
        if(n == 1){
            return lists[0];
        }
        return null;
    }

    ListNode merge2Lists(ListNode first, ListNode second){
        
        ListNode head = new ListNode(-1);
        ListNode curr = head;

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
