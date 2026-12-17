/**
 * Problem: Minimum Path Sum (https://leetcode.com/problems/minimum-path-sum/)
 * Approach: Top-down memoised recursion from the bottom-right cell: f(i, j) = grid[i][j] +
 *           min(f(i-1, j), f(i, j-1)), with f(0, 0) = grid[0][0] and 1e9 for cells outside the
 *           grid. (maximum-path-sum-dp-2 is the tabulated version.)
 * Time: O(n * m)  Space: O(n * m) plus O(n + m) recursion
 */
class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int dp[][] = new int[n][m];
        for (int row[] : dp)
            Arrays.fill(row, -1);
        return find(n-1, m-1, grid, dp);
    }
    int find(int i, int j, int[][] grid, int[][] dp){
        if(i == 0 && j == 0){
            return grid[i][j];
        }
        if(i<0 || j<0 ){
            return (int) Math.pow(10, 9);
        }
        if(dp[i][j] != -1) return dp[i][j];
        int up = grid[i][j] + find(i-1, j, grid, dp);
        int left = grid[i][j] + find(i, j-1, grid, dp);
        return dp[i][j] = Math.min(up, left);
    }
}
//https://leetcode.com/problems/minimum-path-sum/