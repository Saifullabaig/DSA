/**
 * Problem: 3Sum (https://leetcode.com/problems/3sum/)
 * Approach: Sort, then fix each distinct first element and find pairs summing to -nums[i] with two
 *           pointers on the rest. After a match, skip equal values on both sides so no triplet is
 *           repeated; skipping equal first elements does the same for the outer loop.
 * Time: O(n^2)  Space: O(1) extra besides the output (sorting aside)
 */
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(i == 0 || nums[i] != nums[i-1]){
                int lo = i+1, hi = nums.length-1, sum = 0 - nums[i];
                while(lo<hi){
                    if(nums[lo] + nums[hi] == sum){
                        res.add(Arrays.asList(nums[i], nums[lo], nums[hi]));
                        while(lo<hi && nums[lo] == nums[lo+1]) lo++;
                        while(lo<hi && nums[hi] == nums[hi-1]) hi--;
                        lo++;
                        hi--;
                    }
                    else if(nums[lo]+nums[hi]<sum){
                        lo++;
                    }else{
                        hi--;
                    }
                }
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/3sum/