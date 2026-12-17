/**
 * Problem: Unique Morse Code Words (https://leetcode.com/problems/unique-morse-code-words/)
 * Approach: Translate each word to Morse by concatenating the code for each letter, and add the
 *           result to a HashSet; the set's size is the number of distinct transformations.
 * Time: O(total characters)  Space: O(total characters)
 */
class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] morse = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};

        HashSet<String> transformations = new HashSet<>();
        for(String word: words){
            StringBuilder temp = new StringBuilder();
            for(char c: word.toCharArray()){
                temp = temp.append(morse[c - 'a']);
            }
            transformations.add(temp.toString());
        }
        return transformations.size();
    }
}
//https://leetcode.com/problems/unique-morse-code-words/