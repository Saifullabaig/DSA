
/**
 * Problem: Number Game (mock test; the same rules as Codeforces "Simon and Antisimon")
 * Approach: Simulate the game: players alternately take gcd(their number, stones left) stones,
 *           starting with player 0. When the pile reaches 0, the player whose turn it is cannot
 *           move and loses, so the winner is 1 - turn. Each move removes at least one stone.
 * Time: O(n * log(max(a, b, n))) in the worst case  Space: O(1)
 */
class Solution {
    public int numgame(long a, long b, long n) {
        int turn=0;
      while(n>0){
        long stonesTaken = (turn == 0) ? gcd(a, n) : gcd(b, n);
        // System.out.println(stonesTaken);
        if(stonesTaken > n){
          break;
        }
        n = n- stonesTaken;
        turn =  1 - turn;
      }
      return 1-turn;
    }
    private long gcd(long a, long b){
      while(b!=0){
        long temp = b;
        b = a%b;
        a = temp;
      }
      return a;
    }
}


