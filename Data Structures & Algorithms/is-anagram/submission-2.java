class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> m1 = new HashMap<>();
        
        for(Character c:s.toCharArray()){
            m1.put(c, m1.getOrDefault(c, 0)+1);
        }
        for(Character c:t.toCharArray()){
            m1.put(c, m1.getOrDefault(c, 0)-1);
        }

        for(Character key:m1.keySet()){
            if(m1.get(key) != 0){
                return false;
            }
        }
        return true;
    }
}
