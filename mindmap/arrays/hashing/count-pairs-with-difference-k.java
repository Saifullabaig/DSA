/**
 * Problem: Count Number of Pairs With Absolute Difference K
 *          (https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/)
 * Approach: Single pass with a frequency map of earlier elements. Each num pairs with every earlier
 *           num - k and num + k, so add both counts before recording num. Each pair is counted
 *           once, when its second element is reached.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int countKDifference(int[] nums, int k) {
        int res = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: nums){
            res += map.getOrDefault(num-k, 0);
            res += map.getOrDefault(num+k, 0);
            map.put(num, map.getOrDefault(num,0)+1);
        }
        return res;
    }
}
//https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/