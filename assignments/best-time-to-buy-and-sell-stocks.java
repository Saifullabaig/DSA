/**
 * Problem: Best Time to Buy and Sell Stock
 *          (https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
 * Approach: One pass tracking the lowest price seen so far; selling today gives price - minPrice,
 *           and the best such value is the answer.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int price: prices){
            if(price<minPrice){
                minPrice = price;
            }
            else if(price-minPrice > maxProfit){
                maxProfit = price-minPrice;
            }
        }
        return maxProfit;
    }
}
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/