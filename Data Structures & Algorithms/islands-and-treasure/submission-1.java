class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 0){
                    q.offer(new int[]{i, j});
                }
            }
        }
        bfs(grid, q);
    }

    void bfs(int[][] grid, Queue<int[]> q){
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int distance = 1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0;k<size;k++){
                int[] element = q.poll();
                for(int[] direction:directions){
                    int ni = element[0]+direction[0];
                    int nj = element[1]+direction[1];
                    if(ni>=0 && nj>=0 && ni<grid.length && nj < grid[0].length){
                        if(grid[ni][nj] == Integer.MAX_VALUE){
                            grid[ni][nj] = distance;
                            q.offer(new int[]{ni,nj});
                        }
                    }
                }
            }
            distance++;
        }

    }
}
