/**
 * Problem: Online Stock Span (https://leetcode.com/problems/online-stock-span/)
 * Approach: Monotonic stack of (price, span). For a new price, pop every entry with price <= it and
 *           add its span to the current span (those days are covered), then push the new entry.
 * Time: O(1) amortised per call  Space: O(n)
 */
class StockSpanner {

    Stack<int[]> stack;
    public StockSpanner() {
        stack = new Stack<>();
    }
    
    public int next(int price) {
        int span = 1;
        while(!stack.isEmpty() && stack.peek()[0] <= price){
            span += stack.pop()[1];
        }
        stack.push(new int[]{price, span});
        return span;
    }
}//https://leetcode.com/problems/online-stock-span/

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */