class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> subList = new ArrayList<>();
        backtracking(s, subList, result, 0);
        return result;
    }

    void backtracking(String s, List<String> subList, List<List<String>> result, int index){
        if(index == s.length()){
            result.add(new ArrayList<>(subList));
            return;
        }
        for(int i=index;i<s.length();i++){
            String s1 = s.substring(index, i+1);
            if(isPalindrome(s1)){
                subList.add(s1);
                backtracking(s, subList, result, i+1);
                subList.remove(subList.size()-1);
            }
        }
    }

    boolean isPalindrome(String s){
        int i = 0;
        int j = s.length()-1;
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            } else {
                i++;
                j--;
            }
        }
        return true;
    }
}
