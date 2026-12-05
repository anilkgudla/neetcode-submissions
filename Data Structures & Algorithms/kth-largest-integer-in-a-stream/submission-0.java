class KthLargest {

    int k;
    PriorityQueue<Integer> p;
    public KthLargest(int k, int[] nums) {
        p = new PriorityQueue<>();
        this.k = k;
        for(int num:nums){
            add(num);
        }
    }
    
    public int add(int val) {
        p.offer(val);
        if(p.size()>k){
            p.poll();
        }
        return p.peek();
    }
}
