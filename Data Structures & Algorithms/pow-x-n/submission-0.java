class Solution {
    public double myPow(double x, int n) {
        double result = 1;
        long power = Math.abs((long)n);

        while(power>0){
            if(power%2==1){
                result *= x;   
            }
            power=power/2;
            x=x*x;
        }
        return n>0 ? result:1/result;
    }
}
