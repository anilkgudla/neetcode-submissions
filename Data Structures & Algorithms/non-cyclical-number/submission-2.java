class Solution {
    Set<Integer> tempresult = new HashSet<Integer>();
        
    public boolean isHappy(int n) {
        if(n == 1){
            return true;
        } 
        if(tempresult.contains(n)){
            return false;
        } 
        
        tempresult.add(n);
        int result = findSquare(n);
        return isHappy(result);
    }

    int findSquare(int n){
        int result = 0;
        String str = String.valueOf(n);
        for(int i=0;i<str.length();i++){
            int digit = str.charAt(i) - '0';
            result += digit * digit;
        }
        return result;
    }
}
