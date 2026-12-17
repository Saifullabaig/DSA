/**
 * Problem: X of a Kind in a Deck of Cards
 *          (https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/)
 * Approach: The deck can be split into groups of size X exactly when X divides every value's count,
 *           so take the GCD of all counts and check that it is at least 2.
 * Time: O(n + u log n) for u distinct values  Space: O(u)
 */
class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<deck.length;i++){
            map.put(deck[i], map.getOrDefault(deck[i],0)+1);
        }
        int ans=0;
        for(int key: map.keySet()){
            ans = gcd(ans, map.get(key));
        }
        return ans>=2 ? true : false;
    }
    
    public int gcd(int a, int b){
        if(b==0){
            return a ;
        }
        return gcd(b, a%b);
    }
}
//https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/