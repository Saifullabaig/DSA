/**
 * Problem: Find the Highest Altitude (https://leetcode.com/problems/find-the-highest-altitude/)
 * Approach: Running prefix sum of the gains gives the altitude after each step; track its maximum,
 *           starting from the initial altitude 0.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int largestAltitude(int[] gain) {
        int alti = 0;
        int res = 0;
        for(int i=0;i<gain.length;i++){
            alti = alti + gain[i];
            if(alti>res){
                res = alti;
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/find-the-highest-altitude/