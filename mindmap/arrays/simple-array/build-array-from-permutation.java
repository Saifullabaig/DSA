/**
 * Problem: Build Array from Permutation
 *          (https://leetcode.com/problems/build-array-from-permutation/)
 * Approach: Fill a new array directly with res[i] = nums[nums[i]].
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int[] buildArray(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            res[i] = nums[nums[i]];
        }
        return res;
    }
}
//https://leetcode.com/problems/build-array-from-permutation/description/