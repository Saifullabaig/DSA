/**
 * Problem: Check if Every Row and Column Contains All Numbers
 *          (https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/)
 * Approach: Values are in 1..n, so a row or column contains all numbers exactly when it has n
 *           distinct values. Check each row and then each column with a HashSet.
 * Time: O(n^2)  Space: O(n)
 */
class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for(int i=0;i<n;i++){
            HashSet<Integer> hs = new HashSet<>();
            for(int j =0;j<n;j++){
                hs.add(matrix[i][j]);
            }
            if(hs.size() != n){
                return false;
            }
        }
        for(int i=0;i<n;i++){
            HashSet<Integer> hs = new HashSet<>();
            for(int j=0;j<n;j++){
                hs.add(matrix[j][i]);
            }
            if(hs.size() != n){
                return false;
            }
        }
        return true;
    }
}
//https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/