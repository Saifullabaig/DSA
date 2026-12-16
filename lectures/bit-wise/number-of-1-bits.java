/**
 * Problem: Number of 1 Bits (https://leetcode.com/problems/number-of-1-bits/)
 * Approach: Inspect each of the 32 bits by testing n & 1 and shifting right; looping exactly 32
 *           times makes the arithmetic shift safe for negative (unsigned) inputs.
 * Time: O(32)  Space: O(1)
 */
public class Solution {
    // you need to treat n as an unsigned value
    public int hammingWeight(int n) {
        int count = 0;
        for(int i=0;i<32;i++){
            if((n&1) == 1){
                count++;
            }
            n = n>>1;
        }
        return count;
    }
}
//https://leetcode.com/problems/number-of-1-bits/