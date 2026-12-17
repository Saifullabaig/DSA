/**
 * Problem: Longest Increasing Subsequence (mock-test version; same as
 *          https://leetcode.com/problems/longest-increasing-subsequence/)
 * Approach: DP where lis[i] is the length of the longest strictly increasing subsequence ending at
 *           index i. For every earlier j with arr[j] < arr[i], lis[i] = max(lis[i], lis[j] + 1);
 *           the answer is the largest lis[i].
 * Time: O(n^2)  Space: O(n)
 */
class Solution {
    public int lis(int[] arr, int n) {
      // write your code here 
      int[] lis  = new int[n];
      Arrays.fill(lis, 1);
      int maxi = 1;
      for(int i=1;i<n;i++){
        for(int j=0;j<i;j++){
          if(arr[i] > arr[j]){
            // Extend the best subsequence ending at j with arr[i]
            int longestSubSeq = lis[j] + 1;
            lis[i] = Math.max(longestSubSeq, lis[i]);
            maxi = Math.max(maxi, longestSubSeq);
          }
        }
      }
      return maxi;

    }
}