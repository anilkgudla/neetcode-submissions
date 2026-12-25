class Solution {
    int start = 0;
    int maxlen = 0;
    public String longestPalindrome(String s) {
        for(int i =0;i<s.length();i++){
            findsub(i, i, s);
            findsub(i, i+1, s);
        }
        return s.substring(start, start+maxlen);
    }

    void findsub(int i, int j, String s){
        int len = 0;
        while(i>=0 && j<s.length() && s.charAt(i) == s.charAt(j)){
            len = j-i+1;
            if(len>maxlen){
                maxlen = len;
                start = i;
            }
            i--;
            j++;
        }
    }
}
