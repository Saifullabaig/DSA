/**
 * Problem: Basic Calculator (https://leetcode.com/problems/basic-calculator/)
 * Approach: Single pass with a running result, the current number and the sign in front of it. On
 *           '(' the current result and sign are pushed and a fresh sub-expression starts; on ')'
 *           the sub-result is multiplied by the saved sign and added to the saved result. A stack
 *           is only needed for parentheses since the only operators are + and -.
 * Time: O(n)  Space: O(n) for nested parentheses
 */
class Solution {
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();
        int result = 0;
        int number = 0;
        int sign = 1;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                number = 10 * number + (int)(c - '0');
            }else if(c == '+'){
                result += sign * number;
                number = 0;
                sign = 1;
            }else if( c == '-'){
                result += sign * number;
                number = 0;
                sign = -1;
            }else if( c == '('){
                st.push(result);
                st.push(sign);
                sign = 1;
                result = 0;
            }else if(c == ')'){
                result += sign * number;
                number = 0;
                // Pop order mirrors push order: sign first, then the result from before '('
                result *= st.pop();
                result += st.pop();
            }
        }
        if(number != 0){
            result+= sign*number;
        }
        return result;
    }
}
//https://leetcode.com/problems/basic-calculator/
