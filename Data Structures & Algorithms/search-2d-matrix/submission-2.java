class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int i =0;
        int j = matrix.length * matrix[0].length -1;

        while(i<=j){
            int mid = i + (j-i)/2;
            int midElement = matrix[mid/matrix[0].length][mid%matrix[0].length];
            if(midElement == target){
                return true;
            } else if(midElement < target){
                i = mid+1;
            } else {
                j = mid-1;
            }
        }

        return false;
    }
}
