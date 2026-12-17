/**
 * Problem: Count the Number of Consistent Strings
 *          (https://leetcode.com/problems/count-the-number-of-consistent-strings/)
 * Approach: Put the allowed characters in a HashSet, then scan each word and stop at the first
 *           character that is not allowed. A word is consistent if every character was matched.
 * Time: O(|allowed| + total length of words)  Space: O(|allowed|)
 */
class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;
        Set<Character> allSet = new HashSet<>();
        for(int i=0;i<allowed.length();i++){
            allSet.add(allowed.charAt(i));
        }

        for(String word: words){
            int temp = 0;
            for(Character c: word.toCharArray()){
                if(allSet.contains(c))
                {
                    temp++;
                }else{
                    break;
                }
            }
            if(temp == word.length()){
                count++;
            }
        }
        return count;
    }
}
//https://leetcode.com/problems/count-the-number-of-consistent-strings/