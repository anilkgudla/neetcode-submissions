class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> p = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone:stones){
            p.offer(stone);
        }
        while(p.size()>1){
            int k = p.poll() - p.poll();
            if(k!=0){
                p.offer(k);
            }
            
        }
        return p.isEmpty() ? 0: p.peek();

    }
}
