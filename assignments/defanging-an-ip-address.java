/**
 * Problem: Defanging an IP Address (https://leetcode.com/problems/defanging-an-ip-address/)
 * Approach: Copy the address character by character into a StringBuilder, writing "[.]" in place of
 *           every '.'.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public String defangIPaddr(String address) {
        StringBuilder str = new StringBuilder();
        for(char c: address.toCharArray()){
            str.append((c == '.') ? "[.]" : c);
        }
        return str.toString();
    }
}