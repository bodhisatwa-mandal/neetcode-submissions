class MinStack {

    private Stack<Long> stack;
    private long min;

    public MinStack() {
        stack = new Stack<>();
        min=0;
    }
    
    public void push(int val) {
        if(stack.isEmpty()) {
            stack.push(0L);
            min=val;
            return;
        }
        stack.push((long)val-min);
        if(min>val) {
            min=val;
        }
    }
    
    public void pop() {
        long val = stack.pop();
        if(val<0) {
            min = min-val;
        }
    }
    
    public int top() {
        if(stack.peek()<0) {
            return (int)min;
        }
        return (int)(stack.peek()+min);
    }
    
    public int getMin() {
        return (int)min;
    }
}
