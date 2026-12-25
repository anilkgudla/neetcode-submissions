class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int prev1 = 1;
        int prev2 = s.charAt(0) != '0' ? 1 : 0;
            
        for(int i=2;i<=n;i++){
            int curr = 0;
            //Counting Single characters
            if(s.charAt(i-1) != '0'){
                curr = prev2;
            }
            //Counting 2 characters
            int val = Integer.valueOf(s.substring(i-2,i));
            if(val >= 10 && val <=26){
                curr += prev1;
            }
            prev1 = prev2;
            prev2 = curr;
        }
        return prev2;
    }
}
