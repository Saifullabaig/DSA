/**
 * Problem: How Many Numbers Are Smaller Than the Current Number
 *          (https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/)
 * Approach: Sort a copy; the first index where a value appears in the sorted copy equals how many
 *           numbers are smaller than it. Filling the map from right to left leaves that first index
 *           for duplicates. The answer overwrites nums in place.
 * Time: O(n log n)  Space: O(n)
 */
class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int[] snums = Arrays.copyOf(nums, n);
        Map<Integer, Integer> map = new HashMap<>();
        Arrays.sort(snums);
        // Iterate backwards so duplicates end up mapped to their first (smallest) index
        for(int i=n-1;i>=0;i--){
            map.put(snums[i],i);
        }
        for(int i=0;i<n;i++){
            nums[i] = map.get(nums[i]);
        }
        return nums;
    }
}
//https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/