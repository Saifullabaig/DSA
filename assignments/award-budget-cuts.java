import java.io.*;
import java.util.*;

/**
 * Problem: Award Budget Cuts (Pramp interview problem; no LeetCode equivalent)
 * Approach: Sort the grants and walk them in increasing order with a running prefix sum. At index
 *           i, the budget left would be split evenly among the numsLeft remaining grants; if the
 *           current grant times numsLeft exceeds what is left, the cap is available / numsLeft. If
 *           no grant needs capping, the cap is the largest grant.
 * Time: O(n log n)  Space: O(1) extra (sorting aside)
 */
class Solution {
  
  static double findGrantsCap(double[] grantsArray, double newBudget) {
    // your code goes here
    if(grantsArray == null || newBudget == 0){
      return 0;
    }
    int len = grantsArray.length;
    double prefixSum = 0.0;
    Arrays.sort(grantsArray); // 2, 50, 100, 120, 1000
    
    for(int i=0;i<len;i++){
      double curr = grantsArray[i];
      double available = newBudget - prefixSum; // 188
      int numsLeft = len-i;  // 4
      
      if(curr*numsLeft > available){
        return available/numsLeft; // 188 / 4  = 47
      }
      prefixSum += curr;
    }
    return grantsArray[len-1];
  }

  public static void main(String[] args) {

  }

}
