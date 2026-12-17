/**
 * Problem: Contains Duplicate (https://leetcode.com/problems/contains-duplicate/)
 * Approach: Add numbers to a HashSet and return true as soon as one is already present.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            if(set.contains(num)){
                return true;
            }else{
                set.add(num);
            }
        }
        return false;
    }
}
//https://leetcode.com/problems/contains-duplicate/