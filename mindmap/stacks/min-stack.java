/**
 * Problem: Min Stack (https://leetcode.com/problems/min-stack/)
 * Approach: Two stacks: pushStack holds all values and minStack holds the running minimums. A value
 *           is pushed onto minStack when it is <= the current minimum (<= keeps duplicates of the
 *           minimum), and popped from it when the value being removed equals its top. getMin is
 *           then just minStack.peek().
 * Time: O(1) for every operation  Space: O(n)
 */
class MinStack {

    Stack<Integer> pushStack;
    Stack<Integer> minStack;
    public MinStack() {
        pushStack = new Stack<>();
        minStack = new Stack<>();
    }
    
    public void push(int val) {
        pushStack.push(val);
        if(minStack.isEmpty() || val <= minStack.peek()){
            minStack.push(val);
        }
    }
    
    public void pop() {
        // equals(), not ==, because Integer objects outside the cache range are not identical
        if(pushStack.peek().equals(minStack.peek())){
            minStack.pop();
        }
        pushStack.pop();
    }
    
    public int top() {
        return pushStack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */