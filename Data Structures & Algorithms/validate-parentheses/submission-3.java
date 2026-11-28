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
                if(d.peek() != '{'){
                    return false;
                } else {
                    d.pop();
                }
            } else if(c == ']'){    
                if(d.peek() != '['){
                    return false;
                } else {
                    d.pop();
                }
            } else if(c == ')' ){
                if(d.peek() != '('){
                    return false;
                } else {
                    d.pop();
                }
            }
               
        }
        if(d.isEmpty()){
            return true;
        }
        return false;
    }
}
