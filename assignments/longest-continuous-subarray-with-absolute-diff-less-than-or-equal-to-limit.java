/**
 * Problem: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit
 *          (https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/)
 * Approach: Sliding window whose contents are kept in a TreeMap (value -> count), so the window's
 *           min and max are firstKey() and lastKey(). The window never shrinks: when it becomes
 *           invalid it slides by one (drop nums[j], j++), so its size stays at the best valid
 *           length found and the answer is i - j at the end.
 * Time: O(n log n)  Space: O(n)
 */
class Solution {
    public int longestSubarray(int[] nums, int limit) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int j =0, i;
        for(i=0;i<nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            // Invalid: shift the window right by one instead of shrinking it
            if(map.lastKey() - map.firstKey() > limit){
                map.put(nums[j], map.get(nums[j]) - 1);
                if(map.get(nums[j]) == 0) map.remove(nums[j]);
                j++;
            }
        }
        return i-j;
    }
}
//https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/