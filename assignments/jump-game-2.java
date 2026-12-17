/**
 * Problem: Jump Game II (https://leetcode.com/problems/jump-game-ii/)
 * Approach: Greedy BFS over ranges: coverage is the farthest index reachable with one more jump
 *           from the current range. When i reaches the end of the current range (lastJumpInd), a
 *           jump is taken and the range extends to coverage; return as soon as it covers the last
 *           index.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int jump(int[] nums) {
        int totalJumps = 0;
        int destination = nums.length-1;
        int coverage = 0, lastJumpInd = 0;
        if(nums.length == 1) return 0;
        for(int i=0;i<nums.length;i++){
            coverage = Math.max(coverage, i+nums[i]);
            if(i == lastJumpInd){
                lastJumpInd = coverage;
                totalJumps++;

                if(coverage >= destination){
                    return totalJumps;
                }
            }
        }
        return totalJumps;
    }
}