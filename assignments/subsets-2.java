/**
 * Problem: Subsets II (https://leetcode.com/problems/subsets-ii/)
 * Approach: Sort, then backtrack: every recursion node records the current subset, and the loop
 *           picks the next element from ind onwards, skipping a value equal to the one just tried
 *           at the same depth so duplicate subsets are not produced.
 * Time: O(2^n * n)  Space: O(n) recursion besides the output
 */
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        find(0, nums, ans, new ArrayList<Integer>());
        return ans;
    }
    void find(int ind, int[] nums, List<List<Integer>> ans, ArrayList<Integer> ds){
        ans.add(new ArrayList<>(ds));
        for(int i=ind;i<nums.length;i++){
            // Same value at the same depth would give an identical subset
            if(i!=ind && nums[i] == nums[i-1]) continue;
            ds.add(nums[i]);
            find(i+1, nums, ans, ds);
            ds.remove(ds.size()-1);
        }
    }
}
//https://leetcode.com/problems/subsets-ii/description/