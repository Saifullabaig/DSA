/**
 * Problem: Find Pivot Index (https://leetcode.com/problems/find-pivot-index/)
 * Approach: Build two inclusive running sums: suff[i] is the sum of nums[0..i] (from the left) and
 *           pref[i] is the sum of nums[i..n-1] (from the right); the names are swapped relative to
 *           their usual meaning. Both include nums[i], so they are equal exactly when the left and
 *           right sums around i match; return the first such i.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int[] suff = new int[n];
        int[] pref = new int[n];
        suff[0] = nums[0];
        pref[n-1] = nums[n-1];
        int k = 0;
        for(int i=1;i<n;i++){
            k = n-i-1;
            suff[i] = nums[i] + suff[i-1];
            pref[k] = nums[k] + pref[k+1];
        }

        for(int j=0;j<nums.length;j++){
            if(suff[j] == pref[j]){
                return j;
            }
        }
        return -1;
    }
}
//https://leetcode.com/problems/find-pivot-index/