/**
 * Problem: Remove Duplicates from Sorted Array
 *          (https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
 * Approach: Two pointers: i marks the end of the unique prefix and j scans ahead; whenever nums[j]
 *           differs from nums[i], it is the next unique value and is written to i + 1. The unique
 *           count is i + 1.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length == 0) return 0;
        int i=0;
        for(int j=1;j<nums.length;j++){
            if(nums[i]!=nums[j]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }
}
//https://leetcode.com/problems/remove-duplicates-from-sorted-array/