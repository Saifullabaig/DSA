/**
 * Problem: Remove Stones to Minimize the Total
 *          (https://leetcode.com/problems/remove-stones-to-minimize-the-total/)
 * Approach: Greedy with a max-heap: k times, take the largest pile and remove floor(pile / 2)
 *           stones (keep pile - pile / 2), since halving the largest pile removes the most stones.
 *           Sum what is left.
 * Time: O(n + k log n)  Space: O(n)
 */
class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((x, y) -> (y-x));
        for(int p: piles){
            pq.add(p);
        }
        for(int i=0;i<k;i++){
            int top= pq.poll();
            pq.add(top - (top/2));
        }
        int ans = 0;
        while(!pq.isEmpty()){
            ans+=pq.poll();
        }
        return ans;
    }
}
//leetcode.com/problems/remove-stones-to-minimize-the-total/