/**
 * Problem: Divide Array Into Equal Pairs
 *          (https://leetcode.com/problems/divide-array-into-equal-pairs/)
 * Approach: Count occurrences of each value in a fixed-size frequency array (values are bounded by
 *           500). The array can be split into equal pairs only if every value appears an even
 *           number of times, so return false on the first odd count.
 * Time: O(n + 1000)  Space: O(1000), i.e. O(1) for the bounded value range
 */
class Solution {
    public boolean divideArray(int[] nums) {
        int[] temp = new int[1000];
        for(int num:nums){
            temp[num]++;
        }
        for(int i=0;i<temp.length;i++){
            if(temp[i]%2!=0){
                return false;
            }
        }
        return true;
    }
}
//https://leetcode.com/problems/divide-array-into-equal-pairs/