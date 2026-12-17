/**
 * Problem: Minimum Bit Flips to Convert Number
 *          (https://leetcode.com/problems/minimum-bit-flips-to-convert-number/)
 * Approach: Compare the lowest bits of start and goal, count the positions where they differ, and
 *           shift both right until both are zero. Equivalent to counting the set bits of start ^
 *           goal.
 * Time: O(32)  Space: O(1)
 */
class Solution {
    public int minBitFlips(int start, int goal) {
        int res = 0;
        while(start != 0 || goal != 0){
            if((start & 1) != (goal & 1)) res++;
            start = start >> 1;
            goal = goal >> 1;
        }
        return res;
    }
}
//https://leetcode.com/problems/minimum-bit-flips-to-convert-number/