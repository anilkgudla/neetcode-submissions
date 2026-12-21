class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int r = heights.length;
        int c = heights[0].length;
        boolean[][] pacific = new boolean[r][c];
        boolean[][] atlantic = new boolean[r][c];
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<r;i++){
            dfs(heights, pacific, i, 0);
            dfs(heights, atlantic, i, c-1);
        }
        for(int i=0;i<c;i++){
            dfs(heights, pacific, 0, i);
            dfs(heights, atlantic, r-1, i);
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(pacific[i][j] && atlantic[i][j]){
                    result.add(new ArrayList<>(List.of(i,j)));
                }
            }
        }
        return result;
    }

    void dfs(int[][] heights, boolean[][] visited, int i, int j){
        visited[i][j] = true;
        int[][] directions = {{0,1}, {1,0}, {-1,0}, {0,-1}};
        for(int[] direction:directions){
            int ni = i+direction[0];
            int nj = j+direction[1];
            if(ni>=0 && nj>=0 && ni<heights.length && nj<heights[0].length && !visited[ni][nj] && heights[i][j] <= heights[ni][nj]){
                visited[ni][nj] = true;
                dfs(heights, visited, ni, nj);
            }
        }
    }
}
