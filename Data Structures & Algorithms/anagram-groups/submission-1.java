class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> resultMap = new HashMap<>();
        for (String str: strs){
            int count[] = new int[26];
            //populate char counts
            for(char c:str.toCharArray()){
                count[c-'a']++;
            }
            //create string
            StringBuilder s = new StringBuilder();
            for(int c:count){
                s.append('#').append(c);
            }
            String signature = s.toString();
            resultMap.computeIfAbsent(signature, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(resultMap.values());
    }
}
