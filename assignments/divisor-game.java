/**
 * Problem: Divisor Game (https://leetcode.com/problems/divisor-game/)
 * Approach: Math: the player facing an even number can always subtract 1 and hand an odd number
 *           back, and an odd number only has odd divisors so the opponent always gets an even
 *           number back. Whoever starts with an even n wins.
 * Time: O(1)  Space: O(1)
 */
class Solution {
    public boolean divisorGame(int n) {
        return n%2 == 0;
    }
}
//https://leetcode.com/problems/divisor-game/