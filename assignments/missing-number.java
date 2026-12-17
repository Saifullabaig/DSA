/**
 * Problem: Missing Number (https://leetcode.com/problems/missing-number/)
 * Approach: The numbers 0..n sum to n(n + 1)/2; subtracting the actual sum leaves the missing
 *           number.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int allSum = n*(n+1)/2;
        int givenSum = 0;
        for(int num: nums){
            givenSum += num;
        }
        return allSum - givenSum;
    }
}
//https://leetcode.com/problems/missing-number/