/**
 * Problem: Find Target Indices After Sorting Array
 *          (https://leetcode.com/problems/find-target-indices-after-sorting-array/)
 * Approach: Sort the array, then collect every index whose value equals the target; indices come
 *           out already in increasing order.
 * Time: O(n log n)  Space: O(1) extra besides the output (sorting aside)
 */
class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(nums[i] == target){
                res.add(i);
            }
        }
        return res;
    }
}