/**
 * Problem: Maximum Sum Circular Subarray
 *          (https://leetcode.com/problems/maximum-sum-circular-subarray/)
 * Approach: Kadane for the maximum subarray and, in the same pass, for the minimum subarray. The
 *           best wrapping subarray is total - minSum. If maxSum <= 0 every number is non-positive
 *           and wrapping would give an empty subarray, so return maxSum.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int maxSum = nums[0], minSum = nums[0], curMax=0, curMin=0;
        int totalSum = 0;
        for(int num : nums){
            curMax = Math.max(curMax + num, num);
            maxSum = Math.max(maxSum, curMax);
            curMin = Math.min(curMin + num, num);
            minSum = Math.min(minSum, curMin);
            totalSum+=num;
        }
        return maxSum>0? Math.max(maxSum, totalSum-minSum) : maxSum;
    }
}
//https://leetcode.com/problems/maximum-sum-circular-subarray/