/**
 * Problem: Decode Ways (https://leetcode.com/problems/decode-ways/)
 * Approach: DP where dp[i] is the number of ways to decode the first i characters. The last digit
 *           alone adds dp[i - 1] if it is 1-9, and the last two digits add dp[i - 2] if they form
 *           10-26.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int numDecodings(String s) {
        int[] dp = new int[s.length()+1];
        dp[0] = 1;
        dp[1] = s.charAt(0) == '0' ? 0 : 1;
        for(int i=2;i<dp.length;i++){
            int oneDigit = Integer.valueOf(s.substring(i-1, i));
            int twoDigit = Integer.valueOf(s.substring(i-2, i));
            if(oneDigit>=1){
                dp[i] += dp[i-1];
            }
            if(twoDigit >= 10 && twoDigit <= 26){
                dp[i] += dp[i-2];
            }
        }
        return dp[s.length()];
    }
}
//https://leetcode.com/problems/decode-ways/