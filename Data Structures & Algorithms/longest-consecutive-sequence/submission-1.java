class Solution {
    public int longestConsecutive(int[] nums) {
        //Find the starting element of the sequence, find the length of that sequence and compare it against global max
        Set<Integer> s = new HashSet<>();
        for(int num:nums){
            s.add(num);
        }
        int result = 0;
        for(int num:s){
            if(s.contains(num-1)){
                continue;
            }
            int length = 1;
            while(s.contains(num+1)){
                length++;
                num++;
            }
            result = Math.max(result, length);
        }
        return result;
    }
}
