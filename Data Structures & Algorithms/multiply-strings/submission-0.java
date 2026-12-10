class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }
        int m = num1.length();
        int n = num2.length();
        int[] result = new int[m+n];

        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int res = mul + result[i+j+1];
                result[i+j+1] = res%10;
                result[i+j] += res/10;
            }
        }

        StringBuilder s = new StringBuilder();
        for(int res:result){
            if(s.isEmpty() && res == 0){
                continue;
            }
            s.append(res);
        }

        return s.toString();
    }
}
