/**
 * Problem: Largest Rectangle in Histogram
 *          (https://leetcode.com/problems/largest-rectangle-in-histogram/)
 * Approach: For each bar, find how far a rectangle of its height can extend: monotonic stacks give
 *           the nearest smaller bar on the left (leftSmall = its index + 1) and on the right
 *           (rightSmall = its index - 1). The area for bar i is (rightSmall - leftSmall + 1) *
 *           heights[i]; take the maximum.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] leftSmall = new int[n];
        int[] rightSmall = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                leftSmall[i] = 0;
            }else{
                leftSmall[i] = st.peek()+1;
            }
            st.push(i);
        }
        while(!st.isEmpty()) st.pop();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                rightSmall[i] = n-1;
            }else{
                rightSmall[i] = st.peek()-1;
            }
            st.push(i);
        }
        int maxArea = 0;
        for(int i=0;i<n;i++){
            maxArea = Math.max(maxArea, (rightSmall[i] - leftSmall[i] + 1)*heights[i]);
        }
        return maxArea;
    }
}
//https://leetcode.com/problems/largest-rectangle-in-histogram/
