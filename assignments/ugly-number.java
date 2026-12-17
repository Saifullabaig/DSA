/**
 * Problem: Ugly Number (https://leetcode.com/problems/ugly-number/)
 * Approach: Divide out all factors of 2, 3 and 5; the number is ugly if what remains is 1. 0 is
 *           handled separately (it would loop forever).
 * Time: O(log n)  Space: O(1)
 */
class Solution {
    public boolean isUgly(int n) {
        if(n==0)return false;
        while(n%2==0)n=n/2;
        while(n%3==0)n=n/3;
        while(n%5==0)n=n/5;
        return n==1;

    }
}
//https://leetcode.com/problems/ugly-number/