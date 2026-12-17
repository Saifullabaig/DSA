/**
 * Problem: Happy Number (https://leetcode.com/problems/happy-number/)
 * Approach: Repeatedly replace n with the sum of the squares of its digits, remembering seen values
 *           in a HashSet. The process either reaches 1 (which then repeats) or enters a cycle; stop
 *           at the first repeat and check whether it is 1.
 * Time: O(log n) per step, with a small bounded number of steps  Space: O(number of steps)
 */
class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while(!seen.contains(n)){
            seen.add(n);
            int sum = 0;
            while(n>0){
                int temp = n%10;
                sum += temp * temp;
                n = n/10;
            }
            n = sum;
        }
        return n == 1;
    }
}
//https://leetcode.com/problems/happy-number/