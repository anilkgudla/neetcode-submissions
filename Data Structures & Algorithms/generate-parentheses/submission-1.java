class Solution {
    public List<String> generateParenthesis(int n) {
        StringBuilder currentString = new StringBuilder();
        List<String> result = new ArrayList<>();
        backtracking(0,0,n,currentString,result);
        return result;
    }

    void backtracking(int open, int close, int n, StringBuilder currentString, List<String> result){
        if(open == n && close == n){
            result.add(currentString.toString());
            return;
        }

        if(open < n){
            currentString.append('(');
            backtracking(open+1, close, n, currentString, result);
            currentString.deleteCharAt(currentString.length() -1);
        }

        if(close < open){
            currentString.append(')');
            backtracking(open, close+1, n, currentString, result);
            currentString.deleteCharAt(currentString.length() -1);
        }
        
    }
}
