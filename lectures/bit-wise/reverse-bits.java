/**
 * Problem: Reverse Bits (https://leetcode.com/problems/reverse-bits/)
 * Approach: For 32 iterations, shift the answer left to make room and append n's lowest bit, then
 *           shift n right. The bit read first ends up as the most significant bit of the answer.
 * Time: O(32)  Space: O(1)
 */
public class Solution {
    // you need treat n as an unsigned value
    public int reverseBits(int n) {
        int ans = 0;
        for(int i=0;i<32;i++){
            ans = ans << 1;
            if((n&1) == 1){
                ans++;
            }
            n = n>>1;
        }
        return ans;
    }
}
//https://leetcode.com/problems/reverse-bits/