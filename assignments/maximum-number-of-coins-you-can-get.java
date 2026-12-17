/**
 * Problem: Maximum Number of Coins You Can Get
 *          (https://leetcode.com/problems/maximum-number-of-coins-you-can-get/)
 * Approach: Greedy: in each round Alice takes the largest pile, you take the second largest and Bob
 *           gets the smallest. So among the largest 2n/3 piles in descending order you get every
 *           second one. A counting sort (frequency array up to the max pile) walks the piles from
 *           largest to smallest.
 * Time: O(n + max(piles))  Space: O(max(piles))
 */
class Solution {
    public int maxCoins(int[] piles) {
        int max = 0;
        int n = piles.length;
        for(int i: piles){
            if(max<i) max = i;
        }
        int[] freq = new int[max+1];
        for(int i: piles){
            freq[i]++;
        }
        int coins = 0;
        int chance = n/3;
        int turn = 1;
        int i = max;
        while(chance != 0){
            if(freq[i]>0){
                // Alice's pick: skip it; the next pile goes to us
                if(turn == 1) turn = 0;
                else{
                    chance--;
                    turn =1;
                    coins+=i;
                }
                freq[i]--;
            }else{
                i--;
            }
        }
        return coins;
    }
}
//https://leetcode.com/problems/maximum-number-of-coins-you-can-get/