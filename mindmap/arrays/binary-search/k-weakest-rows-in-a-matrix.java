/**
 * Problem: The K Weakest Rows in a Matrix
 *          (https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/)
 * Approach: Soldiers (1s) come before civilians in each row, so binary search finds the last 1; its
 *           index (soldiers - 1) works as a strength key. Rows are sorted by (strength, index) and
 *           the first k row indices are returned.
 * Time: O(m log n + m log m)  Space: O(m)
 */
class Solution {
  public int[] kWeakestRows(int[][] mat, int k) {
    int[] ans = new int[k];
    int[][] candidates = new int[mat.length][2];

    for (int i = 0; i < mat.length; ++i) {
      candidates[i][0] = search(mat[i]);
      candidates[i][1] = i;
    }

    Arrays.sort(candidates, (a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);

    for (int i = 0; i < k; ++i)
      ans[i] = candidates[i][1];

    return ans;
  }
  int search(int[] arr){
    int left = 0;
    int right = arr.length-1;
    while(left<=right){
        int mid = left + (right - left)/2;
        if(arr[mid] == 0){
            right = mid - 1;
        }else{
            left = mid + 1;
        }
    }
    return right;
  }
}
//https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/