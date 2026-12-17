/**
 * Problem: To Lower Case (https://leetcode.com/problems/to-lower-case/)
 * Approach: Walk the characters and add 32 to every 'A'-'Z' code, which maps it to the lowercase
 *           letter in ASCII. The commented-out method is the one-line library version.
 * Time: O(n)  Space: O(n)
 */
class Solution {

    // public String toLowerCase(String s) {
    //     return s.toLowerCase();
    // }

    public String toLowerCase(String s) {
        char ch[] = s.toCharArray();
        for(int i=0;i<s.length();i++){
            if(ch[i]>='A' && ch[i]<='Z'){
                int asci_val = ch[i];
                asci_val = asci_val + 32;
                ch[i] = (char)asci_val;
            }
        }
        String str = String.valueOf(ch);
        return str;
    }
}