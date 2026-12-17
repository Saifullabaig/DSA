/**
 * Problem: Minimum Number of Increments on Subarrays to Form a Target Array
 *          (https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/)
 * Approach: Greedy: scanning left to right, an increase over the previous value (cur - prev) needs
 *           that many new operations to start here, while a decrease can be covered by operations
 *           already running. Sum the positive differences.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int minNumberOperations(int[] target) {
        int res = 0, prev = 0;
        for(int cur: target){
            if(cur > prev){
                res += cur-prev;
            }
            prev = cur;
        }
        return res;
    }
}
//https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/