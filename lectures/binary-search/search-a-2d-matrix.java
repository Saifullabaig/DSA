/**
 * Problem: Search a 2D Matrix (https://leetcode.com/problems/search-a-2d-matrix/)
 * Approach: Runs an ordinary binary search on each row in turn and stops at the first row that
 *           contains the target. (Because the matrix is globally sorted, a single binary search
 *           over r * c indices would also work in O(log(r * c)).)
 * Time: O(r log c)  Space: O(1)
 */
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r=matrix.length, c=matrix[0].length;
        boolean res = true;
        for(int[] row:matrix){
            res=search(row, target);
            if(res) break;
        }
        return res;
    }

    boolean search(int[] row, int target){
        int l=0,r=row.length-1;
        while(l<=r){
            int mid = (l+r)/2;
            if(row[mid] == target){
                return true;
            }
            else if(row[mid]>target){
                r = mid-1;
            }else{
                l = mid + 1;
            }
        }
        return false;
    }
}
//https://leetcode.com/problems/search-a-2d-matrix/description/