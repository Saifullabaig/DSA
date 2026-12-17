/**
 * Problem: Sort Array By Parity (https://leetcode.com/problems/sort-array-by-parity/)
 * Approach: One pass partition, like Lomuto: j marks where the next even number goes; each even
 *           nums[i] is swapped to position j and j advances.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int[] sortArrayByParity(int[] nums) {
       int j = 0;
       for(int i=0;i<nums.length;i++){
           if(nums[i]%2 == 0){
               int temp = nums[j];
               nums[j] = nums[i];
               nums[i] = temp;
               j++;
           }
       }
       return nums;
    }
}