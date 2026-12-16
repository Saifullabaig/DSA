/**
 * Problem: Find the City With the Smallest Number of Neighbors at a Threshold Distance
 *          (https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/)
 * Approach: Floyd-Warshall computes all-pairs shortest paths (float matrix, so INF + INF cannot
 *           overflow). For each city, count the cities reachable within distanceThreshold and keep
 *           the one with the fewest; using <= in the comparison breaks ties toward the larger
 *           index, as the problem requires.
 * Time: O(n^3)  Space: O(n^2)
 */
class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        float[][] dp = new float[n][n];
        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
			/* If int[][] Arrays.fill(dp[i],12345); */
            dp[i][i] = 0;
        }
        for(int[] edge : edges){
            dp[edge[0]][edge[1]] = edge[2];
            dp[edge[1]][edge[0]] = edge[2];
        }
        
        for(int k = 0; k < n; k++){
            for(int i = 0; i < n; i++) {
                for(int j = 0; j < n; j++) {
                    // Allow k as an intermediate city on the path i -> j
                    dp[i][j] = Math.min(dp[i][j],dp[i][k] + dp[k][j]);
                }
            }
        }
        int maxVisits = n+1;
        int result = -1;
        
        for(int i = 0; i < n; i++) {
            int visit = 0;
            for(int j = 0; j < n; j++) {
                if(dp[i][j] <= distanceThreshold) visit++;
            }
            if(visit <= maxVisits){
                result = i;
                maxVisits = Math.min(maxVisits,visit);
            }
        }
        return result;
    }
}
//https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/