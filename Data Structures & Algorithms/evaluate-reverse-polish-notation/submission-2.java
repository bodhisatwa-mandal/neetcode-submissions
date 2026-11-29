class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        int left, right;
        for(String s: tokens) {
            if(s.equals("+")) {
                right = stack.pop();
                left = stack.pop();
                stack.push(left+right);
            } else if(s.equals("*")) {
                right = stack.pop();
                left = stack.pop();
                stack.push(left*right);
            } else if(s.equals("-")) {
                right = stack.pop();
                left = stack.pop();
                stack.push(left-right);
            } else if(s.equals("/")) {
                right = stack.pop();
                left = stack.pop();
                stack.push(left/right);
            } else {
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}
