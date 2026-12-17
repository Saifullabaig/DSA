/**
 * Problem: Unique Paths (https://leetcode.com/problems/unique-paths/)
 * Approach: Memoised recursion from (0, 0): the number of paths from a cell is the sum of paths
 *           from the cell below and the cell to the right, with 1 at the target and 0 outside the
 *           grid.
 * Time: O(m * n)  Space: O(m * n) plus O(m + n) recursion
 */
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j] = -1;
            }
        }
        return countPaths(0, 0, m, n, dp);
    }

    private int countPaths(int i, int j, int m, int n, int[][] dp){
        if(i==(m-1) && j==(n-1)){
            return 1;
        }
        if(i>=m || j>=n){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }else{
            return dp[i][j] = countPaths(i+1, j, m, n, dp) + countPaths(i, j+1, m, n, dp);
        }
    }
}
//https://leetcode.com/problems/unique-paths/