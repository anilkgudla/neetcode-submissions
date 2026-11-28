class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int windowcount = nums.length - k + 1;
        int[] arr = new int[windowcount];
        Deque<Integer> d = new ArrayDeque<>();
        int j = 0;
        for(int i=0;i<nums.length;i++){
            while(!d.isEmpty() && nums[d.peekLast()]<nums[i]){
                d.removeLast();
            }
            d.addLast(i);
            //remove first element if its index is outside window
            while(!d.isEmpty() && d.peekFirst() < i-k+1){
                d.removeFirst();
            }
            if(i>=k-1){
                arr[j++]=nums[d.peekFirst()];
            }
        }
        return arr;
    }
}
