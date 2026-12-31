class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();
        for(String str:strs){
            int[] indexes = new int[26];
            for(Character c:str.toCharArray()){
                int index = c-'a';
                indexes[index]++;
            }
            String indexedstr = Arrays.toString(indexes);
            m.computeIfAbsent(indexedstr, k->new ArrayList<>()).add(str);
        }

        return new ArrayList<>(m.values());
    }
}
