/**
 * Problem: Longest Substring Without Repeating Characters
 *          (https://leetcode.com/problems/longest-substring-without-repeating-characters/)
 * Approach: Sliding window with a map from character to its last index. When s[r] was seen inside
 *           the window, jump the left edge to just past that index (max keeps l from moving
 *           backwards for occurrences before the window). Track the longest window.
 * Time: O(n)  Space: O(min(n, alphabet))
 */
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;
        int n = s.length();
        int maxLen = 0, len = 0;
        Map<Character, Integer> map = new HashMap<>();
        while(r<n){
            if(map.containsKey(s.charAt(r))){
                // max(): an old occurrence left of l must not move the window back
                l = Math.max(l, map.get(s.charAt(r))+ 1);
            }
            len = r-l+1;
            maxLen = Math.max(len, maxLen);
            map.put(s.charAt(r), r);
            r++;
        }
        return maxLen;
    }
}
//https://leetcode.com/problems/longest-substring-without-repeating-characters/