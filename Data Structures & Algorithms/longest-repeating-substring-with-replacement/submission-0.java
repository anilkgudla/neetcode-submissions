class Solution {
    public int characterReplacement(String s, int k) {
        int i = 0;
        int j = 0;
        int maxLength = 0;
        int maxUnique = 0;
        int[] a = new int[26];
        while(j<s.length()){
            a[s.charAt(j)- 'A']++;
            maxUnique = Math.max(maxUnique, a[s.charAt(j)- 'A']);
            while(j-i+1-maxUnique > k){
                a[s.charAt(i)- 'A']--;
                i++;
            }
            maxLength = Math.max(maxLength, j-i+1);
            j++;
        }
        return maxLength;
    }
}
