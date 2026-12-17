import java.util.*;
/**
 * Problem: Sum of Subarray Minimums (mock test; same problem as
 *          https://leetcode.com/problems/sum-of-subarray-minimums/ without the modulo)
 * Approach: Brute force: enumerate every subarray [i, j] and find its minimum with an inner loop,
 *           then add it to the sum. (Keeping a running minimum while j grows would give O(n^2), and
 *           monotonic stacks give O(n).)
 * Time: O(n^3)  Space: O(1)
 */
class Solution {
    public int sumOfMins(int[] arr) {
      int sum = 0;
      for(int i =0;i<arr.length;i++){
        for(int j =i;j<arr.length;j++){
          int mini = Integer.MAX_VALUE;
          for(int k = i;k<=j;k++){
            mini = Math.min(mini, arr[k]);
          }
          sum+=mini;
        }
      }
      return sum;
    }
}
