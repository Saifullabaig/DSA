/**
 * Problem: Pow(x, n) (https://leetcode.com/problems/powx-n/)
 * Approach: Binary exponentiation: while the exponent is odd multiply the answer by x and subtract
 *           1; while it is even square x and halve it. The exponent is copied into a long so
 *           negating Integer.MIN_VALUE does not overflow, and the result is inverted for negative
 *           n.
 * Time: O(log |n|)  Space: O(1)
 */
class Solution {
    public double myPow(double x, int n) {
        long pow = n;
        double ans = 1.0;
        if(pow<0){
            pow = -1*pow;
        }
        while(pow>0){
            if(pow%2 == 1){
                ans = ans * x;
                pow = pow -1;
            }else{
                x=x*x;
                pow = pow/2;
            }
        }
        if(n<0){
            ans = (double)1.0/(double)ans;
        }
        return ans;
    }
}
//https://leetcode.com/problems/powx-n/