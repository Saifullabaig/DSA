/**
 * Problem: Number of Good Pairs (https://leetcode.com/problems/number-of-good-pairs/)
 * Approach: Single pass with a frequency map: when num is seen, it forms a good pair with every
 *           earlier occurrence of the same value, so add the current count before incrementing it.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int numIdenticalPairs(int[] nums) {
        int res = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: nums){
            res += map.getOrDefault(num, 0);
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        return res;
    }
}
//https://leetcode.com/problems/number-of-good-pairs/