/**
 * Problem: Jump Game VI (https://leetcode.com/problems/jump-game-vi/)
 * Approach: DP with a sliding-window maximum. score[i] = nums[i] + max(score[j]) for j in [i - k, i
 *           - 1]. A monotonic deque of (index, score) keeps scores in decreasing order: indices
 *           that left the window are dropped from the front, and entries not better than the new
 *           score are dropped from the back, so the front is always the window maximum.
 * Time: O(n)  Space: O(k)
 */
class Solution {
    public int maxResult(int[] nums, int k) {
        Deque<Pair<Integer, Integer>> dq = new LinkedList<>() {{
            offer(new Pair<>(0, nums[0]));
        }};
        int max = nums[0];
        for(int i=1;i<nums.length;i++){
            while(!dq.isEmpty() && dq.peekFirst().getKey() < i-k){
                dq.pollFirst();
            }
            max = nums[i] + (dq.isEmpty() ? 0 : dq.peekFirst().getValue());
            // A newer, higher score makes older lower scores useless
            while(!dq.isEmpty() && dq.peekLast().getValue() <= max){
                dq.pollLast();
            }
            dq.offerLast(new Pair<>(i, max));
        }
        return max;
    }
}
//https://leetcode.com/problems/jump-game-vi/