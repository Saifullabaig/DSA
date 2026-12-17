/**
 * Problem: Jump Game (https://leetcode.com/problems/jump-game/)
 * Approach: Greedy: track the farthest index reachable so far. If the scan reaches an index beyond
 *           it, that index cannot be reached; otherwise extend reachable with i + nums[i].
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public boolean canJump(int[] nums) {
        int reachable = 0;
        for(int i=0;i<nums.length;i++){
            if(i>reachable) return false;
            reachable = Math.max(reachable, i+nums[i]);
        }
        return true;
    }
}
//https://leetcode.com/problems/jump-game/