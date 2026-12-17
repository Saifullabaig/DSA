/**
 * Problem: Maximize the Confusion of an Exam
 *          (https://leetcode.com/problems/maximize-the-confusion-of-an-exam/)
 * Approach: Run a sliding window twice: once allowing up to k 'T's to be flipped (longest run of
 *           'F'), once allowing up to k 'F's. The window slides instead of shrinking when it has
 *           more than k letters to flip, so its size is the best length; return the larger of the
 *           two.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int p = solve(answerKey, k, 'T');
        return Math.max(p, solve(answerKey, k, 'F'));
    }
    private int solve(String answerKey,int k, char letter){
        int left =0;
        int right = 0;
        int c = 0;
        int ans = 0;
        while(right < answerKey.length()){
            if(answerKey.charAt(right) == letter){
                c++;
            }
            if(c>k){
                if(answerKey.charAt(left) == letter){
                    c--;
                }
                left++;
            }
            ans = Math.max(ans, right-left+1);
            right++;
        }
        return ans;
    }
}
//https://leetcode.com/problems/maximize-the-confusion-of-an-exam/