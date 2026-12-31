class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> m = new HashMap<>();
        for(int num:nums){
            m.put(num, m.getOrDefault(num, 0)+1);
        }
        List<Integer>[] a = new List[nums.length+1];
        for(int i=0;i<a.length;i++){
            a[i] = new ArrayList<>();
        }
        for(int key:m.keySet()){
            a[m.get(key)].add(key);
        }
        int[] result = new int[k];
        int j =0;
        for(int i=a.length-1;i>0 && j<k;i--){
            for(int num:a[i]){
                result[j++] = num;
                if(j==k){
                    break;
                }
            }
        }
        return result;
    }
}
