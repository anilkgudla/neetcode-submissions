class Solution {
    public double myPow(double x, int n) {
        long power = Math.abs((long)n);
        double result = 1;

        while(power>0){
            if(power%2 == 1){
                result *= x;
            }
            x = x*x;
            power = power/2;
        }

        return n>0 ? result : 1/result;
    }
}
