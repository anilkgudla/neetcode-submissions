class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        for(int i =0;i<nums.length;i++){
            if (i==0){
                output[i] = 1;
            } else {
                output[i] = output[i-1]*nums[i-1];
            }
        }
        int suffix = 1;
        for(int i = nums.length-1;i>=0;i--){
            output[i] *= suffix;
            suffix *= nums[i];
        }
        return output;
    }
}  
