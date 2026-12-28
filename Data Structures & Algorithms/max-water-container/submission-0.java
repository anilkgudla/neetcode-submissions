class Solution {
    public int maxArea(int[] heights) {
        int i = 0;
        int j = heights.length-1;
        int maximum = 0;

        while(i<j){
            int left = heights[i];
            int right = heights[j];
            int curr = (j-i)*Math.min(left, right);
            maximum = Math.max(maximum, curr);
            if(left<=right){
                i++;
            } else {
                j--;
            }
        }
        return maximum;
    }
}
