/**
 * Problem: Climbing Stairs (https://leetcode.com/problems/climbing-stairs/)
 * Approach: Bottom-up DP: dp[i] is the number of ways to reach step i, and the last move is 1 or 2
 *           steps, so dp[i] = dp[i - 1] + dp[i - 2] with dp[0] = dp[1] = 1 (Fibonacci).
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i=2;i<=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
}
//https://leetcode.com/problems/climbing-stairs/