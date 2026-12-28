class Solution {
    public int trap(int[] height) {
        int len = height.length;
        int[] leftmax = new int[len];
        int[] rightmax = new int[len];

        int result = 0;

        leftmax[0] = 0;
        rightmax[len-1] = 0;

        for(int i=1;i<len;i++){
            leftmax[i] = Math.max(leftmax[i-1], height[i-1]);
        }

        for(int i=len-2;i>=0;i--){
            rightmax[i] = Math.max(rightmax[i+1], height[i+1]);
        }

        for(int i=0;i<len;i++){
            int temp = Math.min(leftmax[i], rightmax[i]) - height[i];
            if(temp>0){
                result += temp;
            }
        }
        return result;
    }
}
