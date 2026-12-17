/**
 * Problem: Longest Mountain in Array (https://leetcode.com/problems/longest-mountain-in-array/)
 * Approach: dp1[i] is the length of the strictly increasing run ending at i (left to right) and
 *           dp2[i] the strictly decreasing run starting at i (right to left). A peak needs both >
 *           1, and its mountain length is dp1[i] + dp2[i] - 1 (the peak is counted twice).
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        Arrays.fill(dp1, 1);
        Arrays.fill(dp2, 1);
        for(int i=1;i<n;i++){
            if(arr[i-1] < arr[i]){
                dp1[i] = dp1[i-1] + 1;
            }
        }
        for(int i=n-2;i>=0;i--){
            if(arr[i+1] < arr[i]){
                dp2[i] = dp2[i+1] + 1;
            }
        }
        int max = 0;
        for(int i=0;i<n;i++){
            if(dp1[i] > 1 && dp2[i]>1){
                max = Math.max(max, dp1[i]+dp2[i]-1);
            }
        }
        return max;
    }
}
//https://leetcode.com/problems/longest-mountain-in-array/