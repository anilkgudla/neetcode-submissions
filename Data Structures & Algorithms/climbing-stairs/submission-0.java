class Solution {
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
    }
}
