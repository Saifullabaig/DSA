/**
 * Problem: Maximum Score From Removing Stones
 *          (https://leetcode.com/problems/maximum-score-from-removing-stones/)
 * Approach: Greedy simulation with a max-heap: each turn take one stone from each of the two
 *           largest piles and score a point, until fewer than two non-empty piles remain. (The
 *           closed form is min((a + b + c) / 2, a + b + c - max).)
 * Time: O((a + b + c) log 3)  Space: O(1)
 */
class Solution {
    public int maximumScore(int a, int b, int c) {
        int score = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((x, y) -> (y-x));
        pq.add(a);
        pq.add(b);
        pq.add(c);
        while(pq.size()>1){
            int highest = pq.poll()-1;
            int second_highest = pq.poll()-1;
            if(highest > 0){
                pq.add(highest);
            }
            if(second_highest > 0){
                pq.add(second_highest);
            }
            score++;
        }
        return score;
    }
}
//https://leetcode.com/problems/maximum-score-from-removing-stones/