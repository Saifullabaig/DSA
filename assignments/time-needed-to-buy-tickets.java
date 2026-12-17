/**
 * Problem: Time Needed to Buy Tickets (https://leetcode.com/problems/time-needed-to-buy-tickets/)
 * Approach: No simulation needed: by the time person k finishes, each person at or before k has
 *           bought min(tickets[i], tickets[k]) tickets and each person after k has bought
 *           min(tickets[i], tickets[k] - 1), since k finishes before their last round. Sum these
 *           seconds.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int total = 0;

        for (int i = 0; i < tickets.length; i++) {
            if (i <= k) {
                total += Math.min(tickets[i], tickets[k]);
            } else {
                total += Math.min(tickets[i], tickets[k] - 1);
            }
        }

        return total;
    }
}
//https://leetcode.com/problems/time-needed-to-buy-tickets/