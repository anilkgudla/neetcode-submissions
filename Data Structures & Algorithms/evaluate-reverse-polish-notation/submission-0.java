class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> d = new ArrayDeque<>();
        for(String str:tokens){
            try {
                d.push(Integer.parseInt(str));
                continue;
            } catch(NumberFormatException e){
                int b = d.pop();
                int a = d.pop();
                if(str.equals("*")){
                    d.push(a*b);
                } else if(str.equals("+")){
                    d.push(a+b);
                } else if(str.equals("-")){
                    d.push(a-b);
                } else {
                    d.push(a/b);
                }
            }
                
        }
        return d.pop();
    }
}
