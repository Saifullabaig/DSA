/**
 * Problem: Single Element in a Sorted Array
 *          (https://leetcode.com/problems/single-element-in-a-sorted-array/)
 * Approach: Binary search on pair alignment. Before the single element, pairs start at even
 *           indices; after it, at odd ones. Align mid to an even index: if nums[mid] == nums[mid +
 *           1] the pairs are still aligned and the single element is to the right, otherwise it is
 *           at mid or to the left.
 * Time: O(log n)  Space: O(1)
 */
class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0, right = nums.length-1;
        while(left<right){
            int mid = (left + right)/2;
            // Force mid to the first slot of a would-be pair
            if(mid%2 == 1){
                mid--;
            }
            if(nums[mid] == nums[mid+1]){
                left = mid+2;
            }else{
                right = mid;
            }
        }
        return nums[left];
    }
}