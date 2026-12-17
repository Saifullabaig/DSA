/**
 * Problem: Coin Change (https://leetcode.com/problems/coin-change/)
 * Approach: Unbounded-knapsack DP over coins with two 1D rows. prev[t] is the fewest coins to make
 *           t using coins[0..ind-1]; the base row uses only coins[0]. For each coin, curr[t] =
 *           min(not take = prev[t], take = 1 + curr[t - coin]); the take case reads the current row
 *           because the same coin may be reused. 1e9 stands for "impossible".
 * Time: O(n * amount)  Space: O(amount)
 */
class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] prev = new int[amount+1];
        int[] curr = new int[amount+1];

         for (int i = 0; i <= amount; i++) {
            if (i % coins[0] == 0)
                prev[i] = i / coins[0];
            else
                prev[i] = (int) Math.pow(10, 9);
        }

        // Fill the cur array using dynamic programming
        for (int ind = 1; ind < n; ind++) {
            for (int target = 0; target <= amount; target++) {
                int notTake = 0 + prev[target];
                int take = (int) Math.pow(10, 9);

                // If the current element is less than or equal to the target, calculate 'take'
                if (coins[ind] <= target)
                    // curr (not prev): coin ind can be used again
                    take = 1 + curr[target - coins[ind]];

                // Store the minimum result in the cur array
                curr[target] = Math.min(notTake, take);
            }

            // Update prev with cur for the next iteration
            prev = curr.clone();
        }

        // Get the minimum number of elements needed for the target sum
        int ans = prev[amount];

        // If it's not possible to achieve the target sum, return -1
        if (ans >= (int) Math.pow(10, 9))
            return -1;
        return ans;
    }
}
//https://leetcode.com/problems/coin-change/