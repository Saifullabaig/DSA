/**
 * Problem: Rearrange Characters to Make Target String
 *          (https://leetcode.com/problems/rearrange-characters-to-make-target-string/)
 * Approach: Count letters in s and in target. Each copy of target needs freqT[c] of letter c, so
 *           the number of copies is the minimum over target's letters of freqS[c] / freqT[c].
 * Time: O(|s| + |target|)  Space: O(26)
 */
class Solution {
    public int rearrangeCharacters(String s, String target) {
        int[] freqS = new int[26];
        int[] freqT = new int[26];
        for(char ch: s.toCharArray()){
            freqS[ch-'a']++;
        }
        for(char ch: target.toCharArray()){
            freqT[ch - 'a']++;
        }
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<26;i++){
            if(freqT[i] > 0){
                ans = Math.min(ans, freqS[i]/freqT[i]);
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }
}
//https://leetcode.com/problems/rearrange-characters-to-make-target-string/