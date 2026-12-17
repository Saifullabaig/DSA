/**
 * Problem: Maximum Product Difference Between Two Pairs
 *          (https://leetcode.com/problems/maximum-product-difference-between-two-pairs/)
 * Approach: The best choice is the two largest numbers times each other minus the two smallest
 *           times each other. Track the top two and bottom two values in one pass instead of
 *           sorting.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxProductDifference(int[] nums) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        for(int num: nums){
            if(num > max1){
                max2 = max1;
                max1 = num;
            }else if(num > max2){
                max2 = num;
            }
            if(num < min1){
                min2 = min1;
                min1 = num;
            }else if(num < min2){
                min2 = num;
            }
        }
        return (max1 * max2) - (min1 * min2);
    }
}
//https://leetcode.com/problems/maximum-product-difference-between-two-pairs/