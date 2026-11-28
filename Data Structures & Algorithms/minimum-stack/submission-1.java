class MinStack {

    Deque<Integer> s;
    Deque<Integer> t;
    public MinStack() {
        s = new ArrayDeque<>();
        t = new ArrayDeque<>();
    }
    
    public void push(int val) {
        s.push(val);
        if(t.isEmpty() || t.peek() >= val){
            t.push(val);
        }
    }
    
    public void pop() {
        if(s.pop().equals(t.peek())){
            t.pop();
        }
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return t.peek();
    }
}
