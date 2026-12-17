/**
 * Problem: Remove K Digits (https://leetcode.com/problems/remove-k-digits/)
 * Approach: Greedy monotonic increasing stack: while k > 0 and the previous digit is larger than
 *           the current one, removing it makes the number smaller. Any remaining removals come off
 *           the end, then leading zeros are stripped (keeping at least one digit).
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public String removeKdigits(String num, int k) {
      //Write your code here;
      int n = num.length();
      if(n == k) return "0";

      Stack<Character> st = new Stack<>();
      int i = 0;
      while(i<n){
        while(k > 0 && !st.isEmpty() && st.peek() > num.charAt(i)){
          st.pop();
          k--;
        }
        st.push(num.charAt(i));
        i++;
      }
      while(k>0){
        st.pop();
        k--;
      }

      StringBuilder sb = new StringBuilder();
      while(!st.isEmpty()){
        sb.append(st.pop());
      }
      sb.reverse();

      while(sb.length()>1 && sb.charAt(0) == '0'){
        sb.deleteCharAt(0);
      }
      return sb.toString();
     }
}