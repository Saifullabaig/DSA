/**
 * Problem: Contains Duplicate II (https://leetcode.com/problems/contains-duplicate-ii/)
 * Approach: Map each value to the last index where it appeared. If the value appears again within k
 *           positions of that index, return true; otherwise update the index.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                if(Math.abs(i - map.get(nums[i])) <= k) return true;
            }
            map.put(nums[i], i);
        }
        return false;
    }
}
//https://leetcode.com/problems/contains-duplicate-ii/