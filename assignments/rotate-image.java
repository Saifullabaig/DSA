/**
 * Problem: Rotate Image (https://leetcode.com/problems/rotate-image/)
 * Approach: Rotating 90 degrees clockwise equals transposing the matrix (swap above the diagonal
 *           with below) and then reversing each row, both in place.
 * Time: O(n^2)  Space: O(1)
 */
class Solution {
    public void rotate(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        for(int i=0;i<row;i++){
            for(int j=i+1;j<col;j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<row/2;j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][row - j -1];
                matrix[i][row - j -1] = temp;
            }
        }
    }
}
//https://leetcode.com/problems/rotate-image/