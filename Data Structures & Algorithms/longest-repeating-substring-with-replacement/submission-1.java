class Solution {
    public int characterReplacement(String s, int k) {
        int i=0;
        int maxFreq = 0;
        int maxLen = 0;
        int[] arr = new int[26];
        for(int j=0;j<s.length();j++){
            int index = s.charAt(j)-'A';
            arr[index]++;
            maxFreq = Math.max(maxFreq, arr[index]);
            while(j-i+1-maxFreq > k){
                arr[s.charAt(i)- 'A']--;
                i++;
            }
            maxLen = Math.max(maxLen, j-i+1);
        }
        return maxLen;
    }
}
