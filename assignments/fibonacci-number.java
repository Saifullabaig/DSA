/**
 * Problem: Fibonacci Number (https://leetcode.com/problems/fibonacci-number/)
 * Approach: Bottom-up DP table with dp[i] = dp[i - 1] + dp[i - 2], after handling n = 0 and n = 1.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int fib(int n) {
        int[] dp = new int[n+1];
        dp[0] = 0;
        if(n==0) return dp[0];
        dp[1] = 1;
        if(n==1) return dp[1];
        for(int i=2;i<=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
}
//https://leetcode.com/problems/fibonacci-number/