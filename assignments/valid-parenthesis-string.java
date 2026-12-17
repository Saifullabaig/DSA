/**
 * Problem: Valid Parenthesis String (https://leetcode.com/problems/valid-parenthesis-string/)
 * Approach: Greedy range of possible open counts: leftMin assumes each '*' is ')' and leftMax
 *           assumes it is '('. If leftMax drops below 0 there are too many ')'; leftMin is clamped
 *           at 0 because the open count cannot be negative. The string is valid if 0 is still
 *           possible at the end (leftMin == 0).
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public boolean checkValidString(String s) {
        int leftMin = 0, leftMax = 0;

        for(char c : s.toCharArray()){
            if(c == '('){
                leftMin++;
                leftMax++;
            }else if(c == ')'){
                leftMin--;
                leftMax--;
            }else{
                leftMin--;
                leftMax++;
            }
            if(leftMax < 0) return false;
            // Treating a '*' as ')' went too far; it could have been empty instead
            if(leftMin < 0) leftMin = 0;
        }
        return leftMin == 0;
    }
}
//https://leetcode.com/problems/valid-parenthesis-string/