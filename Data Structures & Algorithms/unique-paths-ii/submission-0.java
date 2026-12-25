class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] pathmatrix = new int[m][n];
        for(int i=0;i<m;i++){
            if(obstacleGrid[i][0] == 1){
                break;
            }
            pathmatrix[i][0] = 1;
        }
        for(int i=0;i<n;i++){
            if(obstacleGrid[0][i] == 1){
                break;
            }
            pathmatrix[0][i] = 1;
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(obstacleGrid[i][j] != 1){
                    pathmatrix[i][j] = pathmatrix[i-1][j] + pathmatrix[i][j-1];
                }
            }
        }
        return pathmatrix[m-1][n-1];
    }
}