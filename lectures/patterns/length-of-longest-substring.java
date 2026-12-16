/**
 * Problem: Longest Substring Without Repeating Characters
 *          (https://leetcode.com/problems/longest-substring-without-repeating-characters/)
 * Approach: Variable-size sliding window with a HashSet of the characters in the window. When s[r]
 *           is already in the window, shrink from the left until it is gone, then add s[r] and
 *           update the best length r - l + 1.
 * Time: O(n)  Space: O(min(n, alphabet))
 */
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if(n == 0){
            return 0;
        }
        int max = Integer.MIN_VALUE;
        Set<Character> set = new HashSet<>();
        int l = 0;
        for(int r=0;r<n;r++){
            if(set.contains(s.charAt(r))){
                while(l<r && set.contains(s.charAt(r))){
                    set.remove(s.charAt(l));
                    l++;
                }
            }
            set.add(s.charAt(r));
            max = Math.max(max, r-l+1);
        }
        return max;
    }
}
//https://leetcode.com/problems/longest-substring-without-repeating-characters/