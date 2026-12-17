/**
 * Problem: Decode XORed Array (https://leetcode.com/problems/decode-xored-array/)
 * Approach: Since encoded[i] = arr[i] ^ arr[i + 1] and XOR is its own inverse, arr[i + 1] =
 *           encoded[i] ^ arr[i]. Start from first and rebuild left to right.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int[] decode(int[] encoded, int first) {
        int n = encoded.length;
        int[] res = new int[n+1];
        res[0] = first;
        for(int i = 0;i<n;i++){
            res[i+1] = encoded[i] ^ res[i];
        }
        return res;
    }
}
//https://leetcode.com/problems/decode-xored-array/