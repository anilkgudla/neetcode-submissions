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
                switch(str) {
                    case "+":
                        d.push(a+b);
                        break;
                    case "*":
                        d.push(a*b);
                        break;
                    case "-":
                        d.push(a-b);
                        break;
                    case "/":
                        d.push(a/b);
                        break;
                }
            }
                
        }
        return d.pop();
    }
}
