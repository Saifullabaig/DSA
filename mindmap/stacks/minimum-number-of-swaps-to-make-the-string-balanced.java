/**
 * Problem: Minimum Number of Swaps to Make the String Balanced
 *          (https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/)
 * Approach: Match brackets with a stack and count the ']' that have no '[' to pair with (mismatch).
 *           One swap fixes two unmatched pairs, so the answer is ceil(mismatch / 2) = (mismatch +
 *           1) / 2.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int minSwaps(String s) {
        Stack<Character> st = new Stack<>();
        int mismatch = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == '['){
                st.push('[');
            }else{
                if(!st.isEmpty()){
                    st.pop();
                }else{
                    mismatch++;
                }
            }
        }
        return (mismatch + 1)/2;
    }
}
//https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/