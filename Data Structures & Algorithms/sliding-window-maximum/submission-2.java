class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> d = new ArrayDeque<>();
        int[] o = new int[nums.length-k+1];
        int j = 0;
        for(int i =0;i<nums.length;i++){
            while(!d.isEmpty() && nums[d.peekLast()] < nums[i]){
                d.removeLast();
            }
            d.addLast(i);
            if(!d.isEmpty() && d.peekFirst()<i-k+1){
                d.removeFirst();
            }
            if(i>=k-1){
                o[j++] = nums[d.peekFirst()];
            }
        }
        return o;
    }
}
