class Solution {
    public boolean isValid(String s) {
        Deque<Character> d = new ArrayDeque<>();
        for(Character c:s.toCharArray()){
            if(c == '{' || c == '[' || c == '('){
                d.push(c);
                continue;
            }
            if(d.isEmpty()){
                return false;
            }
            if(c == '}') {
                if(d.pop() != '{'){
                    return false;
                }
            } else if(c == ']'){    
                if(d.pop() != '['){
                    return false;
                }
            } else if(c == ')' ){
                if(d.pop() != '('){
                    return false;
                }
            }
               
        }
        return d.isEmpty();
    }
}
