/**
 * Problem: Maximum Product of the Length of Two Palindromic Subsequences
 *          (https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/)
 * Approach: Brute-force DFS: each character goes into subsequence 1, subsequence 2, or neither (so
 *           the two are disjoint). At the end, if both are palindromes, update the best product of
 *           their lengths. Works because n <= 12.
 * Time: O(3^n * n)  Space: O(n) recursion
 */
class Solution {
    int max = 0;
    public int maxProduct(String s) {
        char[] c = s.toCharArray();
        dfs(c, 0, "", "");
        return max;
    }
    private void dfs(char[] c, int i, String s1, String s2){
        if(i >= c.length){
            if(isPalin(s1) && isPalin(s2)){
                max = Math.max(s1.length()*s2.length(), max);
            }
            return;
        }
        dfs(c, i+1, s1+c[i], s2);
        dfs(c, i+1, s1, s2+c[i]);
        dfs(c, i+1, s1, s2);
    }

    private boolean isPalin(String s){
        int i=0, j=s.length()-1;
        while(i<j){
            if(s.charAt(i) != s.charAt(j))return false;
            i++;
            j--;
        }
        return true;
    }
}
//https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/