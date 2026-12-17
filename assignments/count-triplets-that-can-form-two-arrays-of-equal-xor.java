/**
 * Problem: Count Triplets That Can Form Two Arrays of Equal XOR
 *          (https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/)
 * Approach: a == b means arr[i] ^ ... ^ arr[k] == 0. For every start i, extend k while keeping the
 *           running XOR; whenever it becomes 0, any j in (i, k] splits the range into equal-XOR
 *           halves, which gives k - i triplets.
 * Time: O(n^2)  Space: O(1)
 */
class Solution {
    public int countTriplets(int[] arr) {
        int res=0;
        for(int i=0;i<arr.length;i++)
        {
            int val=arr[i];
            for(int k=i+1;k<arr.length;k++)
             {
                val=val^arr[k];
                if(val==0)
                {
                 // XOR of arr[i..k] is 0, so every j with i < j <= k works
                 res+=(k-i);
                 }
              }
            
        }
        return res;
    }
}
//https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/