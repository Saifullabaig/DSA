/**
 * Problem: Combination Sum II (https://leetcode.com/problems/combination-sum-ii/)
 * Approach: Backtracking on the sorted candidates where each element is used at most once (recurse
 *           with i + 1). At each depth, skip a value equal to the previous one so duplicate
 *           combinations are not generated, and stop as soon as a value exceeds the remaining
 *           target.
 * Time: O(2^n * n) in the worst case  Space: O(n) recursion depth besides the output
 */
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        find(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }
    void find(int ind, int[] arr, int target, List<List<Integer>> ans, ArrayList<Integer> ds){
        if(target == 0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=ind;i<arr.length;i++){
            // Same value already tried at this depth -> would repeat a combination
            if(i>ind && arr[i] == arr[i-1]) continue;
            if(arr[i]>target){
                break;
            }
            ds.add(arr[i]);
            find(i+1, arr, target-arr[i], ans, ds);
            ds.remove(ds.size()-1);
        }
    }
}
//https://leetcode.com/problems/combination-sum-ii/