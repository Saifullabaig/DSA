/**
 * Problem: Maximum Nesting Depth of the Parentheses
 *          (https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/)
 * Approach: A counter stands in for a stack: increment on '(' and decrement on ')'. The largest
 *           value the counter reaches is the nesting depth.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxDepth(String s) {
        int count = 0;
        int maxi = 0;
        for(char c: s.toCharArray()){
            if(c == '('){
                count++;
                if(count>maxi)maxi = count;
            }else if(c == ')'){
                count--;
            }
        } 
        return maxi;
    }
}
//https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/