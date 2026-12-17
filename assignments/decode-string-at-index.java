/**
 * Problem: Decoded String at Index (https://leetcode.com/problems/decoded-string-at-index/)
 * Approach: Never build the decoded string. First compute its total length (a letter adds 1, a
 *           digit d multiplies by d). Then walk backwards, taking k modulo the current length (the
 *           decoded string is a repetition) and undoing each step; the first letter reached with k
 *           == 0 is the answer.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public String decodeAtIndex(String s, int k) {
        long size = 0;
        int n = s.length();
        for(Character c: s.toCharArray()){
            if(Character.isDigit(c)){
                size = size * (c - '0');
            }else{
                size++;
            }
        }
        for(int i=n-1;i>=0;i--){
            // The decoded prefix of length size repeats, so only k mod size matters
            k %= size;
            Character c = s.charAt(i);
            if(k== 0 && Character.isLetter(c)){
                return c.toString();
            }
            if(Character.isDigit(c)){
                size = size / (c - '0');
            }else{
                size--;
            }
        }
        return null;
    }
}
//https://leetcode.com/problems/decoded-string-at-index/