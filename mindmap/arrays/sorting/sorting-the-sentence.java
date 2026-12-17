/**
 * Problem: Sorting the Sentence (https://leetcode.com/problems/sorting-the-sentence/)
 * Approach: Each shuffled word ends with its 1-based position digit, so place the word (minus that
 *           digit) directly at index digit - 1, then join with spaces. No comparison sort is
 *           needed.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public String sortSentence(String s) {
        String[] words = s.split(" ");
        String[] ans = new String[words.length];
        for(String word: words){
            int i = word.length()-1;
            ans[word.charAt(i)-'1'] = word.substring(0, i);   
        }
        return String.join(" ", ans);
    }
}
//https://leetcode.com/problems/sorting-the-sentence/