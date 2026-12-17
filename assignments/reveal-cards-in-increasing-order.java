/**
 * Problem: Reveal Cards In Increasing Order
 *          (https://leetcode.com/problems/reveal-cards-in-increasing-order/)
 * Approach: Simulate the reveal process on positions instead of cards: a queue of indices 0..n-1
 *           replays "reveal the top, move the next to the bottom". Assigning the sorted cards to
 *           indices in reveal order makes them come out in increasing order.
 * Time: O(n log n)  Space: O(n)
 */
class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int n = deck.length;
        int[] res = new int[n];
        Deque<Integer> indices = new LinkedList<>();
        for(int i=0;i<n;i++){
            indices.add(i);
        }
        for(int card: deck){
            int idx = indices.poll();
            res[idx] = card;
            if(!indices.isEmpty()){
                indices.add(indices.poll());
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/reveal-cards-in-increasing-order/