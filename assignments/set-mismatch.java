/**
 * Problem: Set Mismatch (https://leetcode.com/problems/set-mismatch/)
 * Approach: Math with sums: compare the actual sum S and sum of squares S2 with the expected 1..n
 *           values. With X the duplicate and Y the missing number, S - Sn = X - Y and S2 - S2n =
 *           X^2 - Y^2, so X + Y = (X^2 - Y^2) / (X - Y) and both follow. long avoids overflow of
 *           the squared sums.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int[] findErrorNums(int[] nums) {
        long n = nums.length; // size of the array
        // Find Sn and S2n:
        long SN = (n * (n + 1)) / 2;
        long S2N = (n * (n + 1) * (2 * n + 1)) / 6;

        // Calculate S and S2:
        long S = 0, S2 = 0;
        for (int i = 0; i < n; i++) {
            S += nums[i];
            S2 += (long)nums[i] * (long)nums[i];
        }

        //S-Sn = X-Y:
        long val1 = S - SN;

        // S2-S2n = X^2-Y^2:
        long val2 = S2 - S2N;

        //Find X+Y = (X^2-Y^2)/(X-Y):
        val2 = val2 / val1;

        //Find X and Y: X = ((X+Y)+(X-Y))/2 and Y = X-(X-Y),
        // Here, X-Y = val1 and X+Y = val2:
        long x = (val1 + val2) / 2;
        long y = x - val1;

        int[] ans = {(int)x, (int)y};
        return ans;
    }
}
//https://leetcode.com/problems/set-mismatch/