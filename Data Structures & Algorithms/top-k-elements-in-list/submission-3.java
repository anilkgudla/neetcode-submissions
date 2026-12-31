class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> m = new HashMap<>();
        for(int num:nums){
            m.put(num, m.getOrDefault(num, 0)+1);
        }
        PriorityQueue<Integer> q = new PriorityQueue<>(
            (a,b) -> Integer.compare(m.get(b), m.get(a))
        );
        for(int key:m.keySet()){
            q.offer(key);
        }
        int[] result = new int[k];
        for(int i=0;i<k;i++){
            result[i] = q.poll();
        }
        return result;
    }
}
