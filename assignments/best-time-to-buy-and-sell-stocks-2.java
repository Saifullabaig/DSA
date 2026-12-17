/**
 * Problem: Best Time to Buy and Sell Stock II
 *          (https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/)
 * Approach: Greedy: with unlimited transactions, the maximum profit is the sum of every positive
 *           day-to-day increase (buy before each rise, sell at its top).
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for(int i=1;i<prices.length;i++){
            if(prices[i-1]<prices[i]){
                profit += prices[i] - prices[i-1];
            }
        }
        return profit;
    }
}
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/