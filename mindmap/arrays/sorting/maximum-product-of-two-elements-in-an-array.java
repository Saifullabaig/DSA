/**
 * Problem: Maximum Product of Two Elements in an Array
 *          (https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/)
 * Approach: All values are positive, so (a - 1) * (b - 1) is maximised by the two largest elements.
 *           Track the largest and second largest in one pass.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int num: nums){
            if(num > max1){
                max2 = max1;
                max1 = num; 
            }else if(num > max2){
                max2 = num;
            }
        }
        return (max1 - 1) * (max2 - 1);
    }
}
//https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/