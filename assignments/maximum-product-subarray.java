/**
 * Problem: Maximum Product Subarray (https://leetcode.com/problems/maximum-product-subarray/)
 * Approach: Kadane variant tracking both the maximum and minimum product of a subarray ending here,
 *           because multiplying by a negative number turns the minimum into the maximum. On a
 *           negative value swap them first, then extend or restart at nums[i].
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0], min = nums[0], ans = nums[0];
        for(int i = 1;i<nums.length;i++){
            if(nums[i]<0){
                // A negative factor flips which running product is largest
                int temp = max;
                max = min;
                min = temp;
            }
            max = Math.max(nums[i], max*nums[i]);
            min = Math.min(nums[i], min*nums[i]);
            ans = Math.max(ans, max);
        }
        return ans;
    }
}
//https://leetcode.com/problems/maximum-product-subarray/