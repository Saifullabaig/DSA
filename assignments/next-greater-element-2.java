/**
 * Problem: Next Greater Element II (https://leetcode.com/problems/next-greater-element-ii/)
 * Approach: Monotonic stack over a virtually doubled array: iterate i from 2n - 1 down to 0 using
 *           nums[i % n], so elements after the wrap-around are already on the stack. Pop values <=
 *           the current one; the top is the next greater element. Answers are only written for i <
 *           n.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=2*n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums[i%n]){
                st.pop();
            }
            if(i<n){
                if(!st.isEmpty()){
                    nge[i] = st.peek();
                }else{
                    nge[i] = -1;
                }
            }
            st.push(nums[i%n]);
        }
        return nge;
    }
}
//https://leetcode.com/problems/next-greater-element-ii/