/**
 * Problem: Find Greatest Common Divisor of Array
 *          (https://leetcode.com/problems/find-greatest-common-divisor-of-array/)
 * Approach: Find the minimum and maximum in one pass, then return their GCD using the recursive
 *           Euclidean algorithm.
 * Time: O(n + log(max))  Space: O(log(max)) recursion
 */
class Solution {
    public int findGCD(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int num : nums){
            if(min > num){
                min = num;
            }
            if(max < num){
                max = num;
            }
        }
        int gcd = findGcd(min, max);
        return gcd;
    }
    private int findGcd(int a, int b){
        if(a == 0) return b;
        return findGcd(b%a, a);
    }
}
//https://leetcode.com/problems/find-greatest-common-divisor-of-array/