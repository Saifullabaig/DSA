/**
 * Problem: XOR Operation in an Array (https://leetcode.com/problems/xor-operation-in-an-array/)
 * Approach: Generate start + 2i for i in [0, n) and XOR them together.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int xorOperation(int n, int start) {
        int res = 0;
        for(int i =0; i<n; i++)
        {
            res = res^(start+2*i);
        }
        return res;
    }
}
//https://leetcode.com/problems/xor-operation-in-an-array/