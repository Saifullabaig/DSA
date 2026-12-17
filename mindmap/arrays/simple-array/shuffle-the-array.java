/**
 * Problem: Shuffle the Array (https://leetcode.com/problems/shuffle-the-array/)
 * Approach: Interleave the two halves: x_i goes to index 2i and y_i (nums[i + n]) goes to index 2i
 *           + 1.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[2*n];
        for(int i=0;i<n;i++){
            res[2*i] = nums[i];
            res[2*i+1] = nums[i+n];
        }
        return res;
    }
}
//https://leetcode.com/problems/shuffle-the-array/