/**
 * Problem: 132 Pattern (https://leetcode.com/problems/132-pattern/)
 * Approach: Scan from right to left with a decreasing monotonic stack of candidates for the "3".
 *           When a larger nums[i] pops smaller values, the largest popped value becomes secondMax,
 *           the best "2" that has a bigger "3" to its right. If any later (more left) nums[i] is
 *           smaller than secondMax, it is the "1" and a 132 pattern exists.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public boolean find132pattern(int[] nums) {
        int secondMax = Integer.MIN_VALUE;
        Stack<Integer> st = new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            if(secondMax>nums[i]) return true;
            while(!st.isEmpty() && st.peek()<nums[i]){
                // Popped value is smaller than nums[i] and lies to its right -> valid "2" for a "3" of nums[i]
                secondMax = Math.max(secondMax, st.pop());
            }
            st.push(nums[i]);
        }
        return false;
    }
}
//https://leetcode.com/problems/132-pattern/