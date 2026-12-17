/**
 * Problem: Find the Town Judge (https://leetcode.com/problems/find-the-town-judge/)
 * Approach: Net trust score per person: trusting someone subtracts 1 and being trusted adds 1. The
 *           judge trusts nobody and is trusted by all n - 1 others, so they are the only person
 *           with a score of exactly n - 1.
 * Time: O(n + t)  Space: O(n)
 */
class Solution {
    public int findJudge(int n, int[][] trust) {
        if(n==1 && trust.length == 0) return 1;
        int[] count = new int[n+1];
        for(int i=0;i<trust.length;i++){
            count[trust[i][0]]--;
            count[trust[i][1]]++;
        }
        for(int i=0;i<count.length;i++){
            if(count[i] == n-1) return i;
        }
        return -1;
    }
}
//https://leetcode.com/problems/find-the-town-judge/