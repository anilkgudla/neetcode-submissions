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
    // Using hashmap
    /* public Node copyRandomList(Node head) {
        Node currentnode = head;
        Map<Node, Node> m = new HashMap<>();
        
        while(currentnode != null){
            Node duplicate = new Node(currentnode.val);
            m.put(currentnode, duplicate);
            currentnode = currentnode.next;
        }

        currentnode = head;

        while(currentnode != null){
            Node duplicatenode = m.get(currentnode);
            duplicatenode.next = m.get(currentnode.next);
            duplicatenode.random = m.get(currentnode.random);
            currentnode = currentnode.next;
        }
        return m.get(head);
    } */

    // auxiliary space optimal
    public Node copyRandomList(Node head) {
        Node currentnode = head;
        while(currentnode != null){
            Node duplicate = new Node(currentnode.val);
            duplicate.next = currentnode.next;
            currentnode.next = duplicate;
            currentnode = currentnode.next.next;
        }
        currentnode = head;
        while(currentnode != null){
            if(currentnode.random != null){
                currentnode.next.random = currentnode.random.next;
            }
            currentnode = currentnode.next.next;
        }
        currentnode = head;
        Node duplicatenode = new Node(-1);
        Node duplicatehead = duplicatenode;
        while(currentnode != null){
            duplicatenode.next = currentnode.next;
            currentnode.next = currentnode.next.next;
            duplicatenode = duplicatenode.next;
            currentnode = currentnode.next;
        }
        return duplicatehead.next;
    }
}
