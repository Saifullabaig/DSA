/**
 * Problem: Total Appeal of A String (https://leetcode.com/problems/total-appeal-of-a-string/)
 * Approach: cur is the total appeal of all substrings ending at index i. Moving to i, the character
 *           s[i] adds one new distinct character to every substring that starts after its previous
 *           occurrence, i.e. i + 1 - prev[c] substrings (prev stores 1-based last positions). Add
 *           cur to the result at each step.
 * Time: O(n)  Space: O(26)
 */
class Solution {
    public long appealSum(String s) {
        long res = 0, cur = 0;
        long prev[] = new long[26];
        for(int i=0;i<s.length();i++){
            // Substrings ending at i that did not already contain this character gain 1
            cur+=i+1-prev[s.charAt(i) - 'a'];
            prev[s.charAt(i)-'a'] = i+1;
            res += cur;
        }
        return res;
    }
}
//https://leetcode.com/problems/total-appeal-of-a-string/