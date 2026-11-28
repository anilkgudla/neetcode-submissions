class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] b = new boolean[board.length][board[0].length];
        for(int i =0;i<board.length;i++){
            for (int j =0;j<board[0].length;j++){
                if(backtracking(board, b, word, i, j,0)){
                    return true;
                }
            }
        }
        return false;
    }

    boolean backtracking(char[][] board, boolean[][] b, String word, int firstIndex, int secondIndex, int targetIndex){
        if(firstIndex<0 || secondIndex<0 || firstIndex >= board.length || secondIndex >= board[0].length){
            return false;
        }
        if(b[firstIndex][secondIndex]){
            return false;
        }
        if(word.charAt(targetIndex) == board[firstIndex][secondIndex]){
            if (targetIndex == word.length() - 1) {
                return true;
            }
            b[firstIndex][secondIndex] = true;
            boolean found = 
            backtracking(board, b, word, firstIndex, secondIndex+1,targetIndex+1) || 
            backtracking(board, b, word, firstIndex, secondIndex-1,targetIndex+1) || 
            backtracking(board, b, word, firstIndex+1, secondIndex,targetIndex+1) ||
            backtracking(board, b, word, firstIndex-1, secondIndex,targetIndex+1);
            b[firstIndex][secondIndex] = false;
            return found;
        }
        return false;
        
    }
}
