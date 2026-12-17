/**
 * Problem: Subarray Sum Equals K (https://leetcode.com/problems/subarray-sum-equals-k/)
 * Approach: Prefix sums with a hash map of how many times each prefix sum has occurred (starting
 *           with 0 once). A subarray ending here sums to k when an earlier prefix equals sum - k,
 *           so add that count.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int subarraySum(int[] nums, int k) {
        int ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int sum = 0;
        for(int num: nums){
            sum+=num;
            if(map.containsKey(sum-k)){
                ans+=map.get(sum-k);
            }
            map.put(sum, map.getOrDefault(sum, 0)+1);
        }
        return ans;
    }
}
//https://leetcode.com/problems/subarray-sum-equals-k/