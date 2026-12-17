/**
 * Problem: Assign Cookies (https://leetcode.com/problems/assign-cookies/)
 * Approach: Greedy with two pointers on sorted greed factors and cookie sizes: give each cookie to
 *           the least greedy child it can satisfy, otherwise discard it. The number of satisfied
 *           children is the child pointer.
 * Time: O(n log n + m log m)  Space: O(1) extra (sorting aside)
 */
class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int childIndex = 0;
        int cookieIndex = 0;
        while(cookieIndex < s.length && childIndex < g.length){
            if(g[childIndex] <= s[cookieIndex]){
                childIndex++;
            }
            cookieIndex++;
        }
        return childIndex;
    }
}
//https://leetcode.com/problems/assign-cookies/