/**
 * Problem: Number of Steps to Reduce a Number to Zero
 *          (https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/)
 * Approach: Simulate: halve when even, subtract 1 when odd, and count the steps.
 * Time: O(log num)  Space: O(1)
 */
class Solution {
    public int numberOfSteps(int num) {
        int count = 0;
        while(num!=0){
            if(num%2 == 0){
                num = num/2;
            }else{
                num = num-1;
            }
            count++;
        }
        return count;
    }
}
//https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/