/**
 * Problem: Array Partition (https://leetcode.com/problems/array-partition/)
 * Approach: Greedy: after sorting, pair neighbours (0,1), (2,3), ...; each pair's minimum is the
 *           element at the even index. Pairing adjacent values wastes the least of the larger
 *           numbers, which maximises the sum of minimums.
 * Time: O(n log n)  Space: O(1) extra (sorting aside)
 */
class Solution {
    public int arrayPairSum(int[] nums) {
        int max = 0;
        Arrays.sort(nums);
        for(int i = 0; i<nums.length; i=i+2){
            max = max + Math.min(nums[i], nums[i+1]);
        }
        return max;
        
    }
}