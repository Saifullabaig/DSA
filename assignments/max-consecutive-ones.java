/**
 * Problem: Max Consecutive Ones III (https://leetcode.com/problems/max-consecutive-ones-iii/)
 * Approach: Sliding window counting zeros. When the window holds more than k zeros, move the left
 *           edge by one (dropping a zero if it leaves), so the window never shrinks below the best
 *           valid size; record the length whenever the window is valid.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0, r = 0, zeros = 0;
        int maxLen = 0;
        while(r<nums.length){
            if(nums[r] == 0){
                zeros++;
            }
            if(zeros > k){
                if(nums[l] == 0){
                    zeros--;
                }
                l++;
            }
            if(zeros<=k){
                maxLen = Math.max(maxLen, r-l+1);
            }
            r++;
        }
        return maxLen;
    }
}
//https://leetcode.com/problems/max-consecutive-ones-iii/