/**
 * Problem: How Many Numbers Are Smaller Than the Current Number
 *          (https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/)
 * Approach: Sort a copy; the first index of a value in the sorted copy equals how many numbers are
 *           smaller than it. Filling the map from right to left leaves the first index for
 *           duplicates. The answer overwrites nums.
 * Time: O(n log n)  Space: O(n)
 */
class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int[] snum = Arrays.copyOf(nums, n);
        Arrays.sort(snum);
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = n - 1; i >= 0; i--) {
            mp.put(snum[i], i);
        }
        for (int i = 0; i < n; i++) {
            nums[i] = mp.get(nums[i]);
        }
        return nums;
    }
}