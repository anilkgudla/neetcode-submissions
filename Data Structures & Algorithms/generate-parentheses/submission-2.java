class Solution {
    public List<String> generateParenthesis(int n) {
        StringBuilder str = new StringBuilder();
        List<String> result = new ArrayList<>();
        backtracking(0, 0, n, str, result);
        return result;
    }

    void backtracking(int open, int close, int n, StringBuilder str, List<String> result){
        if(open == n && close == n){
            result.add(str.toString());
            return;
        }
        if(open < n){
            str.append('(');
            backtracking(open+1, close, n, str, result);
            str.deleteCharAt(str.length()-1);
        }
        if(close < open){
            str.append(')');
            backtracking(open, close+1, n, str, result);
            str.deleteCharAt(str.length()-1);
        }
    }
}