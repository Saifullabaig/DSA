/**
 * Problem: Remove All Adjacent Duplicates In String
 *          (https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/)
 * Approach: Stack of characters: if the next character equals the top, they cancel and the top is
 *           popped, otherwise push it. The stack holds the result in reverse, so it is popped into
 *           a StringBuilder and reversed.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            if(!st.isEmpty() && st.peek() == s.charAt(i)){
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb = sb.reverse();
        return sb.toString();
    }
}
//https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/