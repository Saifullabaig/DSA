/**
 * Problem: Make Two Arrays Equal by Reversing Subarrays
 *          (https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/)
 * Approach: Reversals can produce any permutation (they generate adjacent swaps), so the arrays can
 *           be made equal exactly when they contain the same multiset. Count arr's values up and
 *           target's values down in one array and check that every count is 0 (values are at most
 *           1000).
 * Time: O(n + 1000)  Space: O(10001)
 */
class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        int[] count = new int[10001];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
            count[target[i]]--;
        }
        for(int i=0;i<1001;i++){
            if(count[i]!=0){
                return false;
            }
        }
        return true;
    }
}
//https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/