class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] r = new HashSet[board.length];
        Set<Character>[] c = new HashSet[board.length];
        Set<Character>[] g = new HashSet[board.length];

        for(int i=0;i<board.length;i++){
            r[i] = new HashSet<>();
            c[i] = new HashSet<>();
            g[i] = new HashSet<>();
        }
        
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                int subgridindex = (i/3)*3 + (j/3);
                if(board[i][j] != '.' & (!r[i].add(board[i][j]) || !c[j].add(board[i][j]) || !g[subgridindex].add(board[i][j]))){
                    return false;
                }
            }
        }
        return true;
    }
}
