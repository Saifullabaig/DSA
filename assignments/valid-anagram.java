/**
 * Problem: Valid Anagram (https://leetcode.com/problems/valid-anagram/)
 * Approach: If the lengths differ, return false. Otherwise count letters up for s and down for t in
 *           one 26-slot array; they are anagrams if every count ends at 0.
 * Time: O(n)  Space: O(26)
 */
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] charCount = new int[26];
        for(int i=0;i<s.length();i++){
            charCount[s.charAt(i)-'a']++;
            charCount[t.charAt(i)-'a']--;
        }
        for(int i=0;i<26;i++){
            if(charCount[i]!=0){
                return false;
            }
        }
        return true;
    }
}
//https://leetcode.com/problems/valid-anagram/