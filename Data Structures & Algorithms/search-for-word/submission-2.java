class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] b = new boolean[board.length][board[0].length];
        int k = 0;
        for(int i=0;i<board.length;i++){
            for (int j =0;j<board[0].length; j++){
                if(board[i][j] == word.charAt(k)){
                    boolean found = backtracking(board, b, word, i, j, k);
                    if(found){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    boolean backtracking(char[][] board, boolean[][] b, String word, int i, int j, int k){
        if(i<0 || i>=board.length || j<0 || j >= board[0].length){
            return false;
        }
        if(b[i][j]) {
            return false;
        }
        if(board[i][j] == word.charAt(k)){
            if(k == word.length()-1){
                return true;
            }
            b[i][j] = true;
            boolean found = backtracking(board, b, word, i+1, j, k+1) || backtracking(board, b, word, i-1, j, k+1) || backtracking(board, b, word, i, j+1, k+1) || backtracking(board, b, word, i, j-1, k+1);
            b[i][j] = false;
            return found;
        }
        return false;
    }
}