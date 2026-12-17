/**
 * Problem: Remove Outermost Parentheses
 *          (https://leetcode.com/problems/remove-outermost-parentheses/)
 * Approach: Track the open depth instead of a stack, starting at 1 for the first '('. A '(' is kept
 *           only if depth > 1 after incrementing and a ')' only if depth > 1 before decrementing,
 *           which drops exactly the outermost pair of each primitive part.
 * Time: O(n)  Space: O(n) for the output
 */
class Solution {
    public String removeOuterParentheses(String s) {
        int len = s.length();
        if(len<=2) return "";
        char[] c = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        int open = 1;
        for(int i=1;i<len;i++){
            if(c[i] == '('){
                open++;
                if(open > 1){
                    sb.append('(');
                }
            }else{
                if(open>1){
                    sb.append(')');
                }
                open--;
            }
        }
        return sb.toString();
    }
}
//https://leetcode.com/problems/remove-outermost-parentheses/