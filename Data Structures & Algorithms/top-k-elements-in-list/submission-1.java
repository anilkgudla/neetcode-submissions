class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();

        for(int num:nums){
            m.put(num, m.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Integer> q = new PriorityQueue<>(
            (a,b) -> Integer.compare(m.get(a), m.get(b))
        );

        for(int key:m.keySet()){
            q.offer(key);
            if(q.size() > k){
                q.poll();
            }
        }

        int[] result = new int[k];
        for(int i=0;i<k;i++){
            result[i] = q.poll();
        }
        return result;
    }
}
