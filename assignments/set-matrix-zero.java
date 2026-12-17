/**
 * Problem: Set Matrix Zeroes (https://leetcode.com/problems/set-matrix-zeroes/)
 * Approach: First pass marks every row and column that contains a 0 in two marker arrays; second
 *           pass zeroes any cell whose row or column is marked. (The first row/column could hold
 *           the markers for O(1) space.)
 * Time: O(m * n)  Space: O(m + n)
 */
class Solution {
    public void setZeroes(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[] rowFreq = new int[row];
        int[] colFreq = new int[col];
        for(int i=0;i<row;i++){
            for(int j=0; j<col;j++){
                if(matrix[i][j] == 0){
                    rowFreq[i] = 1;
                    colFreq[j] = 1;
                }
            }
        }

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(rowFreq[i] == 1 || colFreq[j] == 1){
                    matrix[i][j] = 0;
                }
            }
        }
    }
}
//https://leetcode.com/problems/set-matrix-zeroes/