class ListNode{
    int key;
    int val;
    ListNode prev;
    ListNode next;
    ListNode(){}
    ListNode(int key, int val){
        this.key = key;
        this.val = val;
    }
    ListNode(int key, int val, ListNode prev, ListNode next){
        this.key = key;
        this.val = val;
        this.prev = prev;
        this.next = next;
    }
}

class LRUCache {

    int capacity;
    Map<Integer, ListNode> m;
    ListNode head;
    ListNode tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        m = new HashMap<>();
        head = new ListNode(-1, -1);
        tail = new ListNode(-1, -1);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(m.containsKey(key)){
            ListNode node = m.get(key);
            remove(node);
            addToEnd(node);
            return node.val;
        }
        return -1;
    }

    void remove(ListNode node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    void addToEnd(ListNode node){
        node.prev = tail.prev;
        node.prev.next = node;
        tail.prev = node;
        node.next = tail;
    }
    
    public void put(int key, int value) {
        ListNode node;
        if(m.containsKey(key)){
            node = m.get(key);
            node.val = value;
            remove(node);
        } else {
            if(capacity == m.size()){
                removefirst();
            }
            node = new ListNode(key, value);
            m.put(key, node);
        }
        addToEnd(node);
    }

    void removefirst(){
        m.remove(head.next.key);
        head.next = head.next.next;
        head.next.prev = head;
    }
}
