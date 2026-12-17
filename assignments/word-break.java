/**
 * Problem: Word Break (https://leetcode.com/problems/word-break/)
 * Approach: Memoised recursion on the start position: s[pos..] can be segmented if some prefix
 *           s[pos..i) is a dictionary word and s[i..] can also be segmented. memo caches the answer
 *           for each start.
 * Time: O(n^2 * (substring + dict lookup)), where dict.contains on a List is O(|dict| * L)  Space:
 *       O(n)
 */
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        if(s == null || s.length() == 0 || wordDict == null) return true;
        Boolean[] memo = new Boolean[s.length()];
        return wb(s, wordDict, 0, memo);
    }

    private boolean wb(String s, List<String> dict, int pos, Boolean[] memo){
        if(pos == s.length()) return true;
        if(memo[pos] != null) return memo[pos];

        for(int i=pos+1;i<=s.length();i++){
            String str = s.substring(pos, i);
            if(dict.contains(str) && wb(s, dict, i, memo)){
                memo[pos] = true;
                return true;
            }
        }
        memo[pos] = false;
        return false;
    }
}
//https://leetcode.com/problems/word-break/