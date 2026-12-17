/**
 * Problem: Count Primes (https://leetcode.com/problems/count-primes/)
 * Approach: Sieve of Eratosthenes: for every i with i * i <= n, mark its multiples from 2i as
 *           composite, then count the primes below n. (Starting the inner loop at i * i, and only
 *           for primes, would skip redundant work.)
 * Time: O(n log log n)  Space: O(n)
 */
class Solution {
    public int countPrimes(int n) {
       if(n < 2) return 0;
       boolean[] isPrime = new boolean[n+1];
       Arrays.fill(isPrime, true);
       isPrime[0] = false;
       isPrime[1] = false;
       for(int i = 2; i*i<=n; i++){
        for(int j=2*i;j<=n;j+=i){
            isPrime[j] = false;
        }
       }
       int ans = 0;
       for(int i=0;i<n;i++){
        if(isPrime[i]){
            ans++;
        }
       }
       return ans;
    }
}
//https://leetcode.com/problems/count-primes/