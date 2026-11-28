class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int j = 0;
        Set<Character> set = new HashSet<>();
        int max=0;
        int len=0;
        while(i<=j && j<s.length()){
            if(set.add(s.charAt(j))){
                len++;
                j++;
            } else {
                set.remove(s.charAt(i));
                i++;
                len--;
            }
            max = Math.max(max, len);
                
        }
        return max;
    }
}
