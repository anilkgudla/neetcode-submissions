class Solution {
    public boolean isValidSudoku(char[][] board) {
        int len = board.length;
        Set<Character>[] rows = new HashSet[len];
        Set<Character>[] columns = new HashSet[len];
        Set<Character>[] grids = new HashSet[len];

        for(int i=0;i<len;i++){
            rows[i] = new HashSet<>();
            columns[i] = new HashSet<>();
            grids[i] = new HashSet<>();
        }

        for(int i=0;i<len;i++){
            for(int j=0;j<len;j++){
                int gridindex = (i/3)*3 + (j/3);
                if(board[i][j] != '.' && (!rows[i].add(board[i][j]) || !columns[j].add(board[i][j]) || !grids[gridindex].add(board[i][j]))){
                    return false;
                }
            }
        }
        return true;
    }
}
