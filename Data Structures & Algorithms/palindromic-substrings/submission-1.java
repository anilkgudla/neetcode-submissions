class Solution {
    public int countSubstrings(String s) {
        int result = 0;
    
        int n = s.length();
        for(int i=0;i<n;i++){
            result += findsub(i,i,s);
            result += findsub(i,i+1,s);
        }
        return result;
    }

    int findsub(int i, int j, String s){
        int count = 0;
        while(i>=0 && j<s.length() && s.charAt(i) == s.charAt(j)){
            count++;
            i--;
            j++;
        }
        return count;
    }
}
