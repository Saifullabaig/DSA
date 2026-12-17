/**
 * Problem: Longest Palindromic Substring
 *          (https://leetcode.com/problems/longest-palindromic-substring/)
 * Approach: Expand around centres. For each i, expand an even-length palindrome centred between i -
 *           1 and i and an odd-length one centred at i while the ends match, then step back to the
 *           last matching pair and keep the longest.
 * Time: O(n^2)  Space: O(1)
 */
class Solution {
    public String longestPalindrome(String s) {
        int maxLength = 1;
        int start = 0;
        int len = s.length();
        int low, high ;
        for(int i=1;i<len;i++){
            low= i-1;
            high = i;
            while(low>=0 && high<len && s.charAt(low) == s.charAt(high)){
                --low;
                ++high;
            }
            ++low;
            --high;
            if(s.charAt(low) == s.charAt(high) && high-low+1 > maxLength){
                start = low;
                maxLength = high-low+1;
            }
            low= i-1;
            high = i+1;
            while(low>=0 && high<len && s.charAt(low) == s.charAt(high)){
                --low;
                ++high;
            }
            ++low;
            --high;
            if(s.charAt(low) == s.charAt(high) && high-low+1 > maxLength){
                start = low;
                maxLength = high-low+1;
            }
        }
        return s.substring(start, start+maxLength);
    }
}