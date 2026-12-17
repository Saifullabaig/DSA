/**
 * Problem: Longest Valid Parentheses (https://leetcode.com/problems/longest-valid-parentheses/)
 * Approach: Stack of indices whose bottom is always the index just before the current valid run
 *           (initially -1). '(' pushes its index; ')' pops, and if the stack becomes empty this ')'
 *           is unmatched and becomes the new base, otherwise i - st.peek() is the length of the
 *           valid run ending here.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        int max = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)== '('){
                st.push(i);
            }else{
                st.pop();
                if(st.isEmpty()){
                    st.push(i);
                }else{
                    // Top is the last unmatched index before this valid run
                    int len = i - st.peek();
                    max = Math.max(max, len);
                }
            }
        }
        return max;
    }
}
//https://leetcode.com/problems/longest-valid-parentheses/