class Solution {
    public int maxSubArray(int[] nums) {
        int prev = nums[0];
        int result = nums[0];

        for(int i=1;i<nums.length;i++){
            prev = Math.max(prev+nums[i], nums[i]);
            result = Math.max(result, prev);
        }

        return result;
    }
}
