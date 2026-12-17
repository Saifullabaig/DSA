/**
 * Problem: Implement Power Function
 *          (https://www.interviewbit.com/problems/implement-power-function/)
 * Approach: Binary (fast) exponentiation modulo d: square the base every step and multiply it into
 *           the result when the current bit of n is 1, using long for intermediate products. A
 *           negative base is made positive and, for odd n, the result is mapped back to the
 *           non-negative residue d - res.
 * Time: O(log n)  Space: O(1)
 */
public class Solution {
	public int pow(int x, int n, int d) {
    if (x == 0) return 0;
    long res = 1;
    boolean flag = false;
    if(x < 0){
        if(n%2==1){
            flag = true;
        }
        x = -x;
    }
    
    while(n > 0){
        if(n%2==1){
            res = (res * (long)x)%d;
        }
        n = n/2;
        long sq = (long)x * (long)x;
        x = (int)(sq%d);
    }

    if(flag){
        return (int) d - (int)res;
    }else{
        return (int) res;
    }
	}
}
//https://www.interviewbit.com/problems/implement-power-function/