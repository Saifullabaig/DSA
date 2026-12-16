/**
 * Problem: Maximum Sum of Distinct Subarrays With Length K
 *          (https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/)
 * Approach: Fixed-size sliding window of length k. Maintain the running window sum and a value ->
 *           count map; when sliding, decrement/remove the outgoing element and add the incoming
 *           one. The window has all distinct elements exactly when the map has k keys, and only
 *           then is its sum a candidate for the maximum.
 * Time: O(n)  Space: O(k)
 */
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long max = 0;
        Map<Integer, Integer> map = new HashMap<>();
        long sum = 0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        // map.size() == k means every element in the window is distinct
        if(map.size() == k){
            max = sum;
        }
        int n = nums.length;
        int left = 0;
        for(int i=k;i<n;i++){
            sum -=(long)nums[left];
            sum +=(long)nums[i];

            // Drop the element leaving the window; remove the key once its count hits 0 so size() stays accurate
            map.put(nums[left], map.get(nums[left])-1);
            if(map.get(nums[left]) == 0){
                map.remove(nums[left]);
            }
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if(map.size() == k){
                max = Math.max(max, sum);
            }
            left++;
        }
        return max;

    }
}
//https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/