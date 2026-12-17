/**
 * Problem: Remove K Digits (https://leetcode.com/problems/remove-k-digits/)
 * Approach: Greedy monotonic increasing stack: while k > 0 and the previous digit is larger than
 *           the current one, removing it makes the number smaller. Remaining removals are taken
 *           from the end, then leading zeros are stripped ("0" if nothing is left).
 * Time: O(n) apart from leading-zero removal, which is O(n^2) worst case due to deleteCharAt(0) and
 *       toString in the loop  Space: O(n)
 */
class Solution {
    public String removeKdigits(String num, int k) {
        if(num.length() == 0) return "0";
        Stack<Character> st = new Stack<>();    
        int i =0;
        while(i<num.length()){
            while(k>0 && !st.isEmpty() && st.peek() > num.charAt(i)){
                st.pop();
                k--;
            }
            st.push(num.charAt(i));
            i++;
        }

        while(k>0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();
        while(sb.toString().startsWith("0")){
            sb.deleteCharAt(0);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}
//https://leetcode.com/problems/remove-k-digits/