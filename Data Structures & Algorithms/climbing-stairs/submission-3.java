class Solution {
    //Bottom-up approach (Tabulation approach)
    public int climbStairs(int n){
        
        if (n <= 1) {
            return 1;
        }

        int result = 0;
        int state1 = 1;
        int state2 = 1;

        for(int i=2;i<=n;i++){
            result = state1 + state2;
            state1 = state2;
            state2 = result;
        }
        return result;
    }
    /*
    //Top-down approach (Memoization approach)
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return solvedp(n, dp);
    }

    int solvedp(int n, int[] dp){
        if(n<=1){
            dp[n] = 1;
            return 1;
        } 
        if(dp[n] != -1){
            return dp[n];
        }
        return dp[n] = solvedp(n-1, dp) + solvedp(n-2, dp);
    }*/
}
