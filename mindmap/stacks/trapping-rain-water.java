/**
 * Problem: Trapping Rain Water (https://leetcode.com/problems/trapping-rain-water/)
 * Approach: Two pointers with running maxLeft and maxRight. Always move the side with the lower
 *           bar: its water level is bounded by its own running maximum, because the other side is
 *           known to have a bar at least as tall. The commented-out code is the earlier
 *           prefix/suffix-max array version (O(n) space).
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int trap(int[] height) {
     
        int i = 0, j = height.length -1, maxLeft = 0 , maxRight = 0, water = 0;
        while(i<j){
            // Right side has a bar >= height[i], so left water depends only on maxLeft
            if(height[i]<=height[j]){
                maxLeft = Math.max(maxLeft, height[i]);
                water+=maxLeft - height[i];
                i++;
            }else{
                maxRight = Math.max(maxRight, height[j]);
                water+=maxRight-height[j];
                j--;
            }
        }
        return water;
        
        
//         int n = height.length;
//         int[] leftmax = new int[n];
//         int[] rightmax = new int[n];
//         int water = 0;
        
//         for(int i = 0; i<n ; i++){
//             if(i == 0){
//                 leftmax[0] = height[0];
//                 rightmax[n-1] = height[n-1];
//             } 
//             else {
//                 leftmax[i] = Math.max(height[i], leftmax[i-1]);
//                 rightmax[n-i-1]= Math.max(height[n-i-1], rightmax[n-i]);
//             }
//         }
//         for(int i =0; i<n; i++){
//             water+=Math.min(leftmax[i], rightmax[i]) - height[i];
//         }
//         return water;
    }
}