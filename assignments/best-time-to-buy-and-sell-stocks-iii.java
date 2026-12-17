/**
 * Problem: Best Time to Buy and Sell Stock III
 *          (https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/)
 * Approach: Split the timeline in two. dp[i] is the best single-transaction profit within
 *           prices[0..i] (track the minimum price so far). A right-to-left pass tracks the best
 *           single transaction starting at i or later (prev, using the maximum price to the right)
 *           and combines it with dp[i] to get the best two non-overlapping transactions.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int n = prices.length;
        int[] dp = new int[n];

        for(int i=1;i<n;i++){
            dp[i] = Math.max(dp[i-1], prices[i] - min);
            if(min > prices[i]) min = prices[i];
        }
        int res = dp[n-1];
        int max = prices[n-1];
        int prev = 0;
        for(int i=n-2;i>=0;i--){
            prev = Math.max(prev, max-prices[i]);
            // Best second transaction in [i, n) plus best first transaction in [0, i]
            res = Math.max(res, prev+dp[i]);
            if(max<prices[i]) max = prices[i];
        }
        return res;
    }
}
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/