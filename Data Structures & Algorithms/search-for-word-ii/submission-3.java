class TrieNode {
    TrieNode[] children = new TrieNode[26];
    String inputword;
}

class Solution {
    TrieNode node;
    List<String> result = new ArrayList<>();
    
    Solution() {
        node = new TrieNode();
    }
    
    public List<String> findWords(char[][] board, String[] words) {
        
        result = new ArrayList<>();
        
        if(words.length == 0){
            return result;
        }
        for(String str: words){
            insert(str, node);
        }
        for(int i =0;i<board.length;i++){
            for(int j =0;j<board[0].length;j++){
                dfs(board, node, i, j);
            }
        }
        return result;
    }

    void dfs(char[][] board, TrieNode node, int i, int j){
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || board[i][j] == '#'){
            return;
        }
        char c = board[i][j];
        int index = c - 'a';
        if(node.children[index] == null){
            return;
        }
        board[i][j] = '#';
        TrieNode nextNode = node.children[index];
        if(nextNode.inputword != null){
            result.add(nextNode.inputword);
            nextNode.inputword = null;
        }
        
        dfs(board, nextNode, i+1, j);
        dfs(board, nextNode, i-1, j);
        dfs(board, nextNode, i, j+1);
        dfs(board, nextNode, i, j-1);
        board[i][j] = c;
    }

    void insert(String word, TrieNode node){
        for(int i =0;i<word.length();i++){
            int index = word.charAt(i) - 'a';
            if(node.children[index] == null){
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.inputword = word;
    }
}
