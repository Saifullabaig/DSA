/**
 * Problem: Count Prefixes of a Given String
 *          (https://leetcode.com/problems/count-prefixes-of-a-given-string/)
 * Approach: Count the words for which s.startsWith(word) is true.
 * Time: O(total length of words)  Space: O(1)
 */
class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;
        for(String word: words){
            if(s.startsWith(word)) count++;
        }
        return count;
    }
}
//https://leetcode.com/problems/count-prefixes-of-a-given-string/