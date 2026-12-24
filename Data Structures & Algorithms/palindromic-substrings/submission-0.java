class Solution {
    int result = 0;
    public int countSubstrings(String s) {
        int n = s.length();
        for(int i=0;i<n;i++){
            findsub(i,i,s);
            findsub(i,i+1,s);
        }
        return result;
    }

    void findsub(int i, int j, String s){
        while(i>=0 && j<s.length() && s.charAt(i) == s.charAt(j)){
            result++;
            i--;
            j++;
        }
    }
}
