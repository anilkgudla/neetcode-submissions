class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> firstMap = new HashMap<Character, Integer>();
        HashMap<Character, Integer> secondMap = new HashMap<Character, Integer>();
        
        for (char x : s.toCharArray()) {
            firstMap.put(x, 1 + firstMap.getOrDefault(x, 0));
        }

        for (char y : t.toCharArray()) {
            secondMap.put(y, 1 + secondMap.getOrDefault(y, 0));
        }

        for (char x : firstMap.keySet()) {
            if (!firstMap.get(x).equals(secondMap.getOrDefault(x, 0))) {
                return false;
            }
        }
        return true;
    }
}
