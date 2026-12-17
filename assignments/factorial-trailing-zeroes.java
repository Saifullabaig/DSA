/**
 * Problem: Factorial Trailing Zeroes (https://leetcode.com/problems/factorial-trailing-zeroes/)
 * Approach: Each trailing zero needs a factor 10 = 2 * 5, and 2s are plentiful, so count the
 *           factors of 5 in n!: n/5 + n/25 + n/125 + ..., computed by repeatedly dividing n by 5.
 * Time: O(log n)  Space: O(1)
 */
class Solution {
    public int trailingZeroes(int n) {
        int res = 0;
        while(n>=5){
            res+= n/5;
            n = n/5;
        }
        return res;
    }
}
//https://leetcode.com/problems/factorial-trailing-zeroes/