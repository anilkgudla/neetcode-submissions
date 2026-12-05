class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> p = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone:stones){
            p.offer(stone);
        }
        while(p.size()>1){
            int k = p.poll() - p.poll();
            p.offer(k);
        }
        return p.peek();

    }
}
