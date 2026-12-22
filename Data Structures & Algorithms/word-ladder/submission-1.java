class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if(!wordSet.contains(endWord)){
            return 0;
        }
        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        wordSet.remove(beginWord);
        return bfs(endWord, q, wordSet);
    }

    int bfs(String endWord, Queue<String> q, Set<String> wordSet){
        int level = 1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                String word = q.poll();
                for(int j=0;j<word.length();j++){
                    char[] characters = word.toCharArray();
                    char[] origcharacters = characters;
                    for(int k=0;k<26;k++){
                        characters[j] = (char)('a' + k);
                        String newword = new String(characters);
                        if(newword.equals(endWord)){
                            return level+1;
                        } else if(wordSet.contains(newword)){
                            q.offer(newword);
                            wordSet.remove(newword);
                        }
                    }
                    characters = origcharacters;
                }
            }
            level++;
        }
        return 0;
    }
}
