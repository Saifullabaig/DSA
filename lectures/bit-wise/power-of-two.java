/**
 * Problem: Power of Two (https://leetcode.com/problems/power-of-two/)
 * Approach: A positive power of two has exactly one set bit, and n & (n - 1) clears the lowest set
 *           bit, so the result is 0 only for powers of two. The commented-out block is an earlier
 *           version that counted the set bits.
 * Time: O(1)  Space: O(1)
 */
class Solution {
    public boolean isPowerOfTwo(int n) {
        // int count = 0;
        // for(int i=0;i<32;i++){
        //     if((n & 1) == 1){
        //         count++;
        //     }
        //     n=n>>1;
        // }
        // if(count == 1) return true;
        // return false;
        if(n > 0) {
            if((n&(n-1)) == 0){
                return true;
            }
        }
        return false;
    }
}