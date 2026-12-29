class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                if(i==0 || j==0 || i==m-1 || j==n-1){
                    if(board[i][j] == 'O'){
                        dfs(board, i, j);
                    }
                }
            }
        }
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                if(board[i][j] == 'O'){
                    board[i][j] = 'X';
                } else if(board[i][j] == 'S'){
                    board[i][j] = 'O';
                }
            }
        }
    }

    void dfs(char[][] board, int i, int j){
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || board[i][j] != 'O'){
            return;
        }
        board[i][j] = 'S';
        for(int[] direction:directions){
            dfs(board, i+direction[0], j+direction[1]);
        }
    }
}
