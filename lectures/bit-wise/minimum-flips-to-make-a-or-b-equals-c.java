/**
 * Problem: Minimum Flips to Make a OR b Equal to c
 *          (https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/)
 * Approach: Examine one bit position at a time. If c's bit is 1, we need one flip only when both a
 *           and b have 0 there; if c's bit is 0, every 1 in a or b at that position must be
 *           flipped. Shift all three right until they are all zero.
 * Time: O(32)  Space: O(1)
 */
class Solution {
    public int minFlips(int a, int b, int c) {
        int count = 0;
        while( a>0 | b>0 | c>0){
            if((c&1) == 1){
                if((a&1) == 0 && (b&1)==0){
                    count++;
                }
            }else{
                if((a&1) == 1)
                    count++;
                if((b&1) == 1)
                    count++;
            }
            a = a >> 1;
            b = b >> 1;
            c = c >> 1;
        }
        return count;
    }
}
//https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/