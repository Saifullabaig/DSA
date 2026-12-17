/**
 * Problem: Search in Rotated Sorted Array
 *          (https://leetcode.com/problems/search-in-rotated-sorted-array/)
 * Approach: Modified binary search: at each step one half of [left, right] is sorted. If the left
 *           half is sorted (nums[left] <= nums[mid]) and the target lies within it, search left,
 *           otherwise right; mirror this when the right half is the sorted one.
 * Time: O(log n)  Space: O(1)
 */
class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int left = 0;
        int right = n-1;
        int mid;
        while(left<=right){
            mid = left + (right-left)/2;
            if(nums[mid]==target){
                return mid;
            }
            // Left half [left, mid] is sorted
            else if(nums[mid]>=nums[left]){
                if(target<=nums[mid] && target>=nums[left]){
                    right = mid-1;
                } else{
                    left = mid+1;
                }
            } else{
                if(target>=nums[mid] && target<=nums[right]){
                    left = mid+1;
                } else{
                    right = mid-1;
                }
            }
        }
        return -1;
    }
}
//https://leetcode.com/problems/search-in-rotated-sorted-array/