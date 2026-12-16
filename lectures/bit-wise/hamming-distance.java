/**
 * Problem: Hamming Distance (https://leetcode.com/problems/hamming-distance/)
 * Approach: Compare the lowest bits of x and y, count positions where they differ, then shift both
 *           right until both become zero. Equivalent to counting the set bits of x ^ y.
 * Time: O(number of bits) = O(32)  Space: O(1)
 */
class Solution {
    public int hammingDistance(int x, int y) {
        int count = 0;
        while(x !=0 || y != 0){
            if((x & 1) != (y & 1)){
                count++;
            }
            y >>= 1;
            x >>= 1;
        }
        return count;
    }
}
//https://leetcode.com/problems/hamming-distance/