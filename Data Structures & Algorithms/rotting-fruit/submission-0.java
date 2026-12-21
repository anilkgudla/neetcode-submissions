class Solution {
    Queue<int[]> rottenoranges;
    int freshfruit;
        
    public int orangesRotting(int[][] grid) {
        rottenoranges = new ArrayDeque<>();
        freshfruit = 0;
        for(int i =0;i<grid.length;i++){
            for(int j =0;j<grid[0].length;j++){
                if(grid[i][j] == 2){
                    rottenoranges.offer(new int[]{i, j});
                } else if(grid[i][j] == 1){
                    freshfruit++;
                }
            }
        }
        if(freshfruit == 0){
            return 0;
        }
        if(rottenoranges.isEmpty()){
            return -1;
        }
        return bfs(grid);
    }

    int bfs(int[][] grid){
        int totalminutes = 0;
        int[][] directions = {{0,1}, {0,-1}, {1,0}, {-1,0}};
        while(!rottenoranges.isEmpty()){
            int size = rottenoranges.size();
            boolean rotten = false;
            for(int i=0;i<size;i++){
                int[] element = rottenoranges.poll();
                for(int[] direction:directions){
                    int ni = element[0]+direction[0];
                    int nj = element[1]+direction[1];
                    if(ni>=0 && nj>=0 && ni<grid.length && nj<grid[0].length && grid[ni][nj] == 1){
                        grid[ni][nj] = 2;
                        rotten = true;
                        freshfruit--;
                        rottenoranges.offer(new int[]{ni, nj});
                    }
                }
            }
            if(rotten){
                totalminutes++;
            }
        }
        return freshfruit > 0? -1: totalminutes;
    }
}


