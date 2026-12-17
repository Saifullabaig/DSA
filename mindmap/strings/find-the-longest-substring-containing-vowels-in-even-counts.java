/**
 * Problem: Find the Longest Substring Containing Vowels in Even Counts
 *          (https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/)
 * Approach: Prefix parity bitmask: bit (c - 'a') is toggled every time vowel c appears, so the mask
 *           records which vowels have odd counts so far. A substring has all vowels even exactly
 *           when the masks at its two ends are equal, so remember the first index of each mask
 *           (mask 0 at -1) and maximise i - firstIndex.
 * Time: O(n)  Space: O(1) (at most 32 distinct masks)
 */
class Solution {
    public int findTheLongestSubstring(String s) {
        return util1(s);
    }
    public int util1(String str) {
        int mask = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0, -1);
        int ans = 0;
        for (int i = 0; i < str.length(); i++) {
            if (isVowel(str.charAt(i))) {
                // Flip this vowel's parity bit
                mask = mask ^ (1 << (str.charAt(i) - 'a'));
                if (hm.containsKey(mask)) {
                    ans = Math.max(ans, (i - hm.get(mask)));
                } else {
                    hm.put(mask, i);
                }
            } else {
                if (hm.containsKey(mask)) {
                    ans = Math.max(ans, (i - hm.get(mask)));
                }
            }
        }
        // check edge case
        if (mask == 0) {
            ans = str.length();
        }
        return ans;
    }

    // check weather a vowel or not
    public boolean isVowel(char ch) {
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            return true;
        } else {
            return false;
        }
    }
}
//https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/