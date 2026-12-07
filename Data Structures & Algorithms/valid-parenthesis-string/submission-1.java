class Solution {
    public boolean checkValidString(String s) {
        int openmin = 0;
        int openmax = 0;
        for(char c:s.toCharArray()){
            if(c == '('){
                openmin++;
                openmax++;
            } else if(c == ')'){
                openmin--;
                openmax--;
            } else {
                openmin--;
                openmax++;
            }
            if(openmin < 0){
                openmin = 0;
            }
            if(openmax < 0){
                return false;
            }
        }
        return openmin == 0;
    }
}
