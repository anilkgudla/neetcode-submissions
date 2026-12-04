class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isWord = false;
}
class WordDictionary {

    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode node = root;
        for(int i=0;i<word.length();i++){
            int index = word.charAt(i) - 'a';
            if(node.children[index] == null){
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.isWord = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    boolean dfs(TrieNode node, String word, int index){
        if(index == word.length()){
            return node.isWord;
        }
        char c = word.charAt(index);
        if(c == '.'){
            for(TrieNode child: node.children){
                if(child != null && dfs(child, word, index + 1)){
                    return true;
                }
            }
            return false;
        }

        int otherindex = word.charAt(index) - 'a';
        if(node.children[otherindex] == null){
            return false;
        }
        return dfs(node.children[otherindex], word, index+1);
    }
}
