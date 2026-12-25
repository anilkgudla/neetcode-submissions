class Solution {
    public int maxProduct(int[] nums) {
        int minprod = nums[0];
        int maxprod = nums[0];
        int result = nums[0];
        for(int i=1;i<nums.length;i++){
            int curr = nums[i];
            int prevMin = minprod;
            int prevMax = maxprod;
            minprod = Math.min(curr, Math.min(curr*prevMin, curr*prevMax));
            maxprod = Math.max(curr, Math.max(curr*prevMin, curr*prevMax));
            result = Math.max(result, maxprod);
        }
        return result;
    }
}
