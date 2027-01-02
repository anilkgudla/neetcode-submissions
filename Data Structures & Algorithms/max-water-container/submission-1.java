class Solution {
    public int maxArea(int[] heights) {
        //Maintain global maximum and start from 2 ends, keep updating it, and based on 2 ends value, move in the direction
        int i =0;
        int j = heights.length-1;
        int result = 0;
        while(i<j){
            int left = heights[i];
            int right = heights[j];
            int contains = Math.min(left, right) * (j-i);
            result = Math.max(result, contains);
            if(left<right){
                i++;
            } else {
                j--;
            }
        }
        return result;
    }
}
