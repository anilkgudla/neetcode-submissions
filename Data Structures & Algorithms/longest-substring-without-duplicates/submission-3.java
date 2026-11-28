class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int j = 0;
        HashSet<Character> set = new HashSet<>();
        int max = 0;
        while(j<s.length()){
            if(set.add(s.charAt(j))){
                set.add(s.charAt(j));
                j++;
            } else {
                set.remove(s.charAt(i));
                i++;
            }
            max = Math.max(max, j-i);
        }
        return max;
    }
}
