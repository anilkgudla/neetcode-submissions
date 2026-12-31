class Solution {
    public boolean isPalindrome(String s) {
        int len = s.length();
        int i =0;
        int j = len-1;
        while(i<=j){
            Character leftchar = s.charAt(i);
            Character rightchar = s.charAt(j);
            if(!Character.isLetterOrDigit(leftchar)){
                i++;
                continue;
            }
            if(!Character.isLetterOrDigit(rightchar)){
                j--;
                continue;
            }
            if(Character.toLowerCase(leftchar) != Character.toLowerCase(rightchar)){
                return false;
            }
            i++;
            j--;
            
        }
        return true;
    }
}
