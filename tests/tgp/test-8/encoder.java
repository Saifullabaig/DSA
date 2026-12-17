/*
Encoder
Given an array of words, devise a method to encode these words into a single reference string and an array of indices in such a way that:

The length of the array of words equals the length of the array of indices.
The reference string ends with the '#' character.
For each index indices[i], the substring of the reference string starting at indices[i] and ending before the next '#' character equals words[i].
Your task is to return the length of the shortest possible reference string that can be generated to validly encode the given array of words.

Input Format:

The input consists of an array of words words, where each word consists only of lowercase letters.
Output Format:

Return the length of the shortest reference string s possible of any valid encoding of words.
Example 1
Input
words = ["time", "me", "bell"]
Output
`10`
Explanation:
A valid encoding would be s = "time#bell#" and indices = [0, 2, 5].
words[0] = "time", the substring of s starting from indices[0] = 0 to the next '#' is underlined in "time#bell#"
words[1] = "me", the substring of s starting from indices[1] = 2 to the next '#' is underlined in "time#bell#"
words[2] = "bell", the substring of s starting from indices[2] = 5 to the next '#' is underlined in "time#bell#"
*/
/**
 * Problem: Short Encoding of Words (mock-test "Encoder"; same as
 *          https://leetcode.com/problems/short-encoding-of-words/)
 * Approach: A word can share the encoding of another word it is a suffix of, so all words are
 *           inserted reversed into a trie and only words that are not suffixes of another should be
 *           counted (length + 1 for the '#'). Note: as written, the check uses startsWith on the
 *           same reversed words that were inserted, which is always true, so every word is counted
 *           and suffix words are not removed (e.g. ["time", "me"] gives 8 instead of 5). Counting
 *           only reversed words that end at a leaf of the trie, once each, would fix it.
 * Time: O(total characters)  Space: O(26 * total characters)
 */
class Solution {
  class TrieNode{
    TrieNode[]  children;
    boolean isEndOfWord;

    TrieNode(){
      children = new TrieNode[26];
    }
  }
  class Trie{
    TrieNode root;
    public Trie(){
      root = new TrieNode();
    }
    public void insert(String word){
      TrieNode node = root;
      for(char c: word.toCharArray()){
        if(node.children[c - 'a'] == null){
          node.children[c-'a'] = new TrieNode();
        }
        node = node.children[c-'a'];
      }
      node.isEndOfWord = true;
    }
    public boolean startsWith(String prefix){
      TrieNode node = root;
      for(char c: prefix.toCharArray()){
        if(node.children[c - 'a'] == null){
          return false;
        }
        node= node.children[c - 'a'];
      }
      return true;
    }
  }
    public int minimumLengthEncoding(String[] W) {
      //Write your code here 
      Trie trie = new Trie();
      for(String word: W){
        trie.insert(new StringBuilder(word).reverse().toString());
      }
      int result = 0;
      for(String word: W){
        if(trie.startsWith(new StringBuilder(word).reverse().toString())){
          result += word.length() + 1;
        }
      }
      return result;
   }
}