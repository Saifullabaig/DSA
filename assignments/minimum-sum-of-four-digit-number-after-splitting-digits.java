/**
 * Problem: Minimum Sum of Four Digit Number After Splitting Digits
 *          (https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/)
 * Approach: Extract and sort the four digits. The two smallest go into the tens places and the two
 *           largest into the units places: (d0*10 + d2) + (d1*10 + d3).
 * Time: O(1)  Space: O(1)
 */
class Solution {
    public int minimumSum(int num) {
        int[] digits = new int[4];
        int cur = 0;
        while(num>0){
            digits[cur] = num%10;
            num = num/10;
            cur++;
        }
        Arrays.sort(digits);
        int num1 = digits[0] * 10 + digits[2];
        int num2 = digits[1] * 10 + digits[3];
        return num1 + num2;
    }
}