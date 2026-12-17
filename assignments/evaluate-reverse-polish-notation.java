/**
 * Problem: Evaluate Reverse Polish Notation
 *          (https://leetcode.com/problems/evaluate-reverse-polish-notation/)
 * Approach: Stack evaluation: push numbers; for an operator pop the right operand a and then the
 *           left operand b, and push b op a (order matters for '-' and '/').
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<Integer>();
        int a=0, b =0;
        for(String s: tokens){
            if(s.equals("+")){
                a=st.pop();
                b=st.pop();
                st.push(a+b);
            }
            else if(s.equals("-")){
                a=st.pop();
                b=st.pop();
                st.push(b-a);
            }
            else if(s.equals("*")){
                a=st.pop();
                b=st.pop();
                st.push(a*b);
            }
            else if(s.equals("/")){
                a=st.pop();
                b=st.pop();
                st.push(b/a);
            }else{
                st.push(Integer.parseInt(s));
            }
        }
        return st.pop();
    }
}
//https://leetcode.com/problems/evaluate-reverse-polish-notation/