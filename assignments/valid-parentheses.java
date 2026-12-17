/**
 * Problem: Valid Parentheses (https://leetcode.com/problems/valid-parentheses/)
 * Approach: Push opening brackets onto a stack; each closing bracket must match the bracket on top,
 *           which is then popped. The string is valid if no mismatch occurs and the stack ends
 *           empty.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if( c == '(' || c == '[' || c == '{'){
                st.push(c);
            }else{
                if(st.isEmpty()){
                    return false;
                }else{
                    if(c == ')'){
                        if(st.peek() == '('){
                            st.pop();
                        }else{
                            return false;
                        }
                    }
                    else if(c == '}'){
                        if(st.peek() == '{'){
                            st.pop();
                        }else{
                            return false;
                        }
                    }
                    else if(c == ']'){
                        if(st.peek() == '['){
                            st.pop();
                        }else{
                            return false;
                        }
                    }
                }
            }
        }
        if(st.isEmpty()) return true;
        return false;
    }
}
//https://leetcode.com/problems/valid-parentheses/