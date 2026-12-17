/**
 * Problem: Maximum XOR of Two Numbers in an Array
 *          (https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/)
 * Approach: Build the answer greedily from the highest bit. With the prefixes of all numbers (n &
 *           mask) in a set, try to set the next bit: candidate t is achievable if two prefixes a, b
 *           have a ^ b = t, i.e. a ^ t is also in the set.
 * Time: O(32 * n)  Space: O(n)
 */
class Solution {
    public int findMaximumXOR(int[] nums) {
        int res = 0;
        int mask = 0;
        for (int i = 31; i >= 0; i--) {
            mask |= (1 << i);
            HashSet<Integer> st = new HashSet<>();
            for (int n : nums) {
                st.add(n & mask);
            }
            int t = res | (1 << i);
            for (int it : st) {
                // a ^ b = t  <=>  a ^ t = b, so check the set for a ^ t
                if (st.contains(it ^ t)) {
                    res = t;
                    break;
                }
            }
        }
        return res;
    }
    
}
//https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/