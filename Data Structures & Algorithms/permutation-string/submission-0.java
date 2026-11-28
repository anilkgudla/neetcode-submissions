class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int a1[] = new int[26];
        int a2[] = new int[26];
        int i = 0;
        int j = 0;
        for(Character c:s1.toCharArray()){
            a1[c - 'a']++;
        }
        while(j<s2.length()){
            a2[s2.charAt(j) - 'a']++;
            if(j-i+1 > s1.length()){
                a2[s2.charAt(i) - 'a']--;
                i++;
            } 
            if(j-i+1 == s1.length() && Arrays.equals(a1, a2)){
                return true;
            } 
            j++;
        }
        return false;
    }
}
