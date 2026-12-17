/**
 * Problem: Single Number (https://leetcode.com/problems/single-number/)
 * Approach: XOR all numbers: x ^ x = 0 and x ^ 0 = x, so every pair cancels and only the single
 *           number remains.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int singleNumber(int[] nums) {
        int xor = 0;
        for(int i = 0; i<nums.length; i++){
            xor = xor ^ nums[i];
        }
        return xor;
    }
}
//https://leetcode.com/problems/single-number/