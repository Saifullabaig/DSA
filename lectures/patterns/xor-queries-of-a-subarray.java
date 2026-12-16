/**
 * Problem: XOR Queries of a Subarray (https://leetcode.com/problems/xor-queries-of-a-subarray/)
 * Approach: Prefix XOR: prefXor[i] = arr[0] ^ ... ^ arr[i]. Since x ^ x = 0, the XOR of arr[l..r]
 *           is prefXor[r] ^ prefXor[l - 1] (or just prefXor[r] when l = 0).
 * Time: O(n + q)  Space: O(n)
 */
class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int qs = queries.length;
        int n = arr.length;
        int[] prefXor = new int[n];
        prefXor[0] = arr[0];
        for(int i=1;i<n;i++){
            prefXor[i] = prefXor[i-1] ^ arr[i];
        }
        int[] ans = new int[qs];
        for(int i=0;i<qs;i++){
            int l = queries[i][0];
            int r = queries[i][1];
            if(l == 0) ans[i] = prefXor[r];
            else ans[i] = prefXor[r] ^ prefXor[l-1];
        }
        return ans; 
    }
}
//https://leetcode.com/problems/xor-queries-of-a-subarray/