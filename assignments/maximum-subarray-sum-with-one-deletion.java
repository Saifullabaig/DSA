/**
 * Problem: Maximum Subarray Sum with One Deletion
 *          (https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/)
 * Approach: Kadane with two states for subarrays ending at i: noDelete (standard Kadane) and
 *           oneDelete (exactly one element deleted). oneDelete either extends a previous
 *           one-deletion subarray with arr[i] or deletes arr[i] from the previous noDelete
 *           subarray.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int oneDelete = 0, noDelete = arr[0], max = arr[0];
        for(int i=1;i<n;i++){
            // Keep arr[i] after an earlier deletion, or delete arr[i] itself
            oneDelete = Math.max(oneDelete + arr[i], noDelete);
            noDelete = Math.max(noDelete+arr[i], arr[i]);
            max = Math.max(max, Math.max(oneDelete, noDelete));
        }
        return max;
    }
}
//https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/