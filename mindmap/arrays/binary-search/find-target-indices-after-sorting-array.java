/**
 * Problem: Find Target Indices After Sorting Array
 *          (https://leetcode.com/problems/find-target-indices-after-sorting-array/)
 * Approach: No sort needed: count elements smaller than target (lessTarget) and equal to target
 *           (countTarget). In the sorted array the targets would occupy exactly indices lessTarget
 *           .. lessTarget + countTarget - 1.
 * Time: O(n)  Space: O(1) besides the output
 */
class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
       int countTarget = 0 , lessTarget = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]<target) lessTarget++;
            if(nums[i]==target) countTarget++;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<countTarget; i++){
            ans.add(lessTarget + i);
        }
        return ans;
    }
}
//https://leetcode.com/problems/find-target-indices-after-sorting-array/