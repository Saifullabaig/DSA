/**
 * Problem: Nim Game (https://leetcode.com/problems/nim-game/)
 * Approach: Math: with 1-3 stones per move, any multiple of 4 is a losing position (whatever you
 *           take, the opponent can bring it back to a multiple of 4). You win exactly when n is not
 *           divisible by 4.
 * Time: O(1)  Space: O(1)
 */
class Solution {
    public boolean canWinNim(int n) {
         return n%4!=0;
    }
}
//https://leetcode.com/problems/nim-game/