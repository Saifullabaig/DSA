/**
 * Problem: Find Numbers with Even Number of Digits
 *          (https://leetcode.com/problems/find-numbers-with-even-number-of-digits/)
 * Approach: Count each number's digits by repeated division by 10 and count the numbers whose digit
 *           count is even.
 * Time: O(n * log10(max))  Space: O(1)
 */
class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int num: nums){
            int digitCount = 0;
            int digit = num;
            while(digit > 0){
                digit = digit / 10;
                digitCount+=1;
            }
            if(digitCount%2 == 0){
                count++;
            }
        }
        return count;
    }
}