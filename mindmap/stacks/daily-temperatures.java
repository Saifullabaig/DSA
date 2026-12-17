/**
 * Problem: Daily Temperatures (https://leetcode.com/problems/daily-temperatures/)
 * Approach: Monotonic stack of indices scanned from right to left. Pop days that are not warmer
 *           than today; whatever remains on top is the next warmer day, so the wait is its index
 *           minus i (0 if the stack is empty). Then push today.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && temperatures[st.peek()] <= temperatures[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                res[i] = st.peek() - i;
            }else{
                res[i] = 0;
            }
            st.push(i);
        }
        return res;
    }
}
//https://leetcode.com/problems/daily-temperatures/