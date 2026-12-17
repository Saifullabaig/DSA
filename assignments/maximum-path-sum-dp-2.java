/**
 * Problem: Minimum Path Sum (https://leetcode.com/problems/minimum-path-sum/)
 * Approach: Tabulation where dp[i][j] is the cheapest path sum from (0, 0) to (i, j) moving only
 *           right or down: grid[i][j] + min(dp[i-1][j], dp[i][j-1]). Moves from outside the grid
 *           get a 1e9 penalty so they are never chosen.
 * Time: O(n * m)  Space: O(n * m)
 */
class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0 && j==0){
                    dp[i][j] = grid[i][j];
                }else{
                    int up = grid[i][j];
                    if(i>0){
                        up += dp[i-1][j];
                    }else{
                        up += (int) Math.pow(10, 9);
                    }

                    int left = grid[i][j];
                    if(j>0){
                        left+=dp[i][j-1];
                    }else{
                        left += (int) Math.pow(10, 9);
                    }

                    dp[i][j] = Math.min(up, left);
                }
            }
        }
        return dp[n-1][m-1];
    }
}
//https://leetcode.com/problems/minimum-path-sum/