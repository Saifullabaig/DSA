/**
 * Problem: Unique Morse Code Words (https://leetcode.com/problems/unique-morse-code-words/)
 * Approach: Translate each word into Morse by concatenating letter codes and add it to a HashSet;
 *           the set size is the number of different transformations.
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