class Solution {
    public String minWindow(String s, String t) {
        int need = 0;
        int have = 0;
        int needFreq[] = new int[128];
        int haveFreq[] = new int[128];
        int minLength = Integer.MAX_VALUE;
        int minIndex = 0;

        if(t.length() > s.length()){
            return "";
        }

        for(int k =0;k<t.length();k++){
            needFreq[t.charAt(k)]++;
            if(needFreq[t.charAt(k)] == 1){
                need++;
            }
        }

        int i = 0;
        for(int j=0;j<s.length();j++){
            int jIndex = s.charAt(j);
            haveFreq[jIndex]++;
            if(needFreq[jIndex] == haveFreq[jIndex]){
                have++;
            }
            while(need == have){
                if(j-i+1 < minLength){
                    minLength = j-i+1;
                    minIndex = i;
                }
                int iIndex = s.charAt(i);
                haveFreq[iIndex]--;
                i++;
                if(needFreq[iIndex] > haveFreq[iIndex]){
                    have--;
                }
            }
        }
        if(minLength == Integer.MAX_VALUE){
            return "";
        }
        return s.substring(minIndex, minIndex+minLength);
    }
}
