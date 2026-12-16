/**
 * Problem: Container With Most Water (https://leetcode.com/problems/container-with-most-water/)
 * Approach: Two pointers at both ends. The area is limited by the shorter wall, so always move the
 *           pointer at the shorter wall inward; moving the taller one could never produce a larger
 *           area.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxArea(int[] height) {
        int max = Integer.MIN_VALUE;
        int i = 0;
        int j = height.length-1;
        while(i<j){
            int min = Math.min(height[i], height[j]);
            max = Math.max(max, min*(j-i));
            if(height[i]<height[j]){
                i++;
            }else{
                j--;
            }
        }
        return max;
    }
}
//https://leetcode.com/problems/container-with-most-water/