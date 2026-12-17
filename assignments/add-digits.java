/**
 * Problem: Add Digits (https://leetcode.com/problems/add-digits/)
 * Approach: Recursively replace the number with the sum of its digits until it has a single digit.
 *           (The O(1) digital-root formula 1 + (num - 1) % 9 would also work.)
 * Time: O(log num) overall (each round shrinks the number to a few digits)  Space: O(number of
 *       rounds) recursion
 */
class Solution {
    public int addDigits(int num) {
           return helper(num);
    }

    private int helper(int num){
        if(String.valueOf(num).length() < 2){
            return num;
        }
        int sum = 0;
        while(num!=0){
            sum+=num%10;
            num = num/10;
        }
        return helper(sum);
    }
}
//https://leetcode.com/problems/add-digits/