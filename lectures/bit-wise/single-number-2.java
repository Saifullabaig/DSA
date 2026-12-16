/**
 * Problem: Single Number II (https://leetcode.com/problems/single-number-ii/)
 * Approach: Count set bits per position: for each of the 32 bit positions, count how many numbers
 *           have that bit set. Bits from numbers appearing three times contribute multiples of 3,
 *           so a count not divisible by 3 means the unique number has that bit. The input array is
 *           consumed (shifted) in the process.
 * Time: O(32 * n)  Space: O(1)
 */
class Solution {
    public int singleNumber(int[] nums) {
       long ans = 0;
        int n = nums.length;
        
        for (int i = 0; i < 32; i++) {
            int count = 0;
            
            for (int j = 0; j < n; j++) {
                if ((nums[j] & 1) == 1)
                    count++;
                
                nums[j] >>= 1;
            }
            
            if (count % 3 != 0) {
                // Build in a long so bit 31 does not overflow; the final (int) cast restores the sign for negative answers
                ans = ans + (1L << i);
            }
        }
        
        return (int) ans;
    }
}
//https://leetcode.com/problems/single-number-ii/