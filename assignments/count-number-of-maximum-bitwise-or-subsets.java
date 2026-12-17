/**
 * Problem: Count Number of Maximum Bitwise-OR Subsets
 *          (https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/)
 * Approach: The maximum possible OR is the OR of all elements. Backtracking enumerates every
 *           non-empty subset (each call extends the current subset with a later index) and counts
 *           those whose OR equals that maximum.
 * Time: O(2^n)  Space: O(n) recursion
 */
public class Solution {
    int count=0;
    public int countMaxOrSubsets(int[] nums) {
        int max = 0;
        for(int i:nums)
            max = max | i;
        backtrack(nums,0,max, 0);
        return count;
    }

    private void backtrack(int[] nums,int first,int max, int curr){
        if(max == curr)
            count++;
        if(first>=nums.length) return;

        for(int i = first;i<nums.length;i++){
            backtrack(nums,i+1,max,curr|nums[i]);
        }
    }
}
//https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/