class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }
        return Math.max(robrange(0,n-1,nums), robrange(1,n,nums));
    }

    int robrange(int start, int end, int[] nums){
        int prev1 = 0;
        int prev2 = 0;
        for(int i=start;i<end;i++){
            int curr = Math.max(nums[i]+prev1, prev2);
            prev1 = prev2;
            prev2 = curr;
        }
        return prev2;
    }
}
