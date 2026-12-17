/**
 * Problem: Set Matrix Zeroes (mock-test version that prints the result; same idea as
 *          https://leetcode.com/problems/set-matrix-zeroes/)
 * Approach: Use the first row and first column as marker arrays to get O(1) extra space. Because
 *           matrix[0][0] cannot mark both row 0 and column 0, column 0 gets its own flag col0. The
 *           second pass runs bottom-right to top-left so the markers are read before they are
 *           overwritten.
 * Time: O(m * n)  Space: O(1)
 */
class Solution {
    public void solve(int m, int n, int[][] matrix) {
      int col0=1;
      for(int i=0;i<m;i++){
        if(matrix[i][0] == 0) col0 = 0;
        for(int j=1;j<n;j++){
          if(matrix[i][j] == 0){
            matrix[i][0] = 0;
            matrix[0][j] = 0;
          }
        }
      }

      // Go backwards so row 0 / column 0 markers are applied last
      for(int i=m-1;i>=0;i--){
        for(int j=n-1;j>=1;j--){
          if(matrix[i][0] == 0 || matrix[0][j] == 0){
            matrix[i][j] = 0;
          }
        }
        if(col0 == 0) matrix[i][0] = 0;
      }
      for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
          System.out.print(matrix[i][j]+ " ");
        }
        System.out.println();
      }
    }
}


