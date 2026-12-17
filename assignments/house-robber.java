/**
 * Problem: House Robber (https://leetcode.com/problems/house-robber/)
 * Approach: DP with two rolling variables: prev1 is the best up to the previous house and prev2 the
 *           best up to the one before. For house i, either rob it (nums[i] + prev2) or skip it
 *           (prev1).
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int rob(int[] nums) {
        int prev1 = nums[0];
        int prev2 = 0;
        for(int i=1;i<nums.length;i++){
            int pick = nums[i];
            if(i > 1) pick+= prev2;
            int notPick = 0 + prev1;
            // dp[i] = max(nums[i] + dp[i-2], dp[i-1])
            int curr = Math.max(pick, notPick);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
//https://leetcode.com/problems/house-robber/