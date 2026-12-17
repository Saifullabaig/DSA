import java.util.Stack;
/**
 * Problem: Remove Duplicate Letters (https://leetcode.com/problems/remove-duplicate-letters/)
 * Approach: Greedy monotonic stack. Record the last index of each letter. For each letter not
 *           already in the stack, pop larger letters from the top while they appear again later (so
 *           they can be re-added), then push it. The stack ends up as the lexicographically
 *           smallest string containing each letter once.
 * Time: O(n)  Space: O(1) (26 letters)
 */
class Solution {
    public String removeDuplicateLetters(String s) {
      int[] lastOccurence = new int[26];
      boolean[] seen = new boolean[26];
      Stack<Character> st = new Stack<>();
      for(int i=0;i<s.length();i++){
        lastOccurence[s.charAt(i)-'a']=i;
      }
      for(int i=0;i<s.length();i++){
        char curr = s.charAt(i);
        if(seen[curr - 'a']){
          continue;
        }

        // Pop only if the top is larger and can still be taken later
        while(!st.isEmpty() && curr < st.peek() && i < lastOccurence[st.peek()- 'a']){
          seen[st.peek() - 'a'] = false;
          st.pop();
        }
        st.push(curr);
        seen[curr-'a'] = true;
      }

      StringBuilder result = new StringBuilder();
      while (!st.isEmpty()) {
            result.insert(0, st.pop());
        }

      return result.toString();
    }
}
