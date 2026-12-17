/**
 * Problem: Sliding Window Maximum (https://leetcode.com/problems/sliding-window-maximum/)
 * Approach: Monotonic deque of indices whose values are decreasing. For each i, drop indices that
 *           left the window from the front and indices with smaller values from the back (they can
 *           never be a maximum again), then push i. The front is the maximum of the current window.
 * Time: O(n)  Space: O(k)
 */
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        if(n==0 || k==0){
            return new int[0];
        }
        int[] res = new int[n-k+1];
        Deque<Integer> dq= new ArrayDeque<>();
        for(int i=0;i<n;i++){
            // remove out of bound
            while(!dq.isEmpty() && dq.peekFirst()<=i-k){
                dq.pollFirst();
            }
            // remove smaller elements
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]){
                dq.pollLast();
            }
            
            dq.offerLast(i);
            if(i>=k-1){
                res[i-k+1] = nums[dq.peekFirst()];
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/sliding-window-maximum/