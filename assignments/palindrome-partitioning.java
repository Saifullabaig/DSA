/**
 * Problem: Palindrome Partitioning (https://leetcode.com/problems/palindrome-partitioning/)
 * Approach: Backtracking over cut positions: from start, try every end where s[start..end] is a
 *           palindrome, add that piece, recurse from end + 1 and remove it. Reaching the end of the
 *           string records one partition.
 * Time: O(2^n * n)  Space: O(n) recursion besides the output
 */
class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res= new ArrayList<>();
        dfs(0, s, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int start, String s, ArrayList<String> currentList, List<List<String>> res){
        if(start>=s.length()){
            res.add(new ArrayList<>(currentList));
        }

        for(int end = start;end<s.length();end++){
            if(isPalindrome(start, end, s)){
                currentList.add(s.substring(start, end+1));
                dfs(end+1, s, currentList, res);
                currentList.remove(currentList.size()-1);
            }
        }
    }

    private boolean isPalindrome(int start, int end, String s){
        while(start<end){
            if(s.charAt(start++) != s.charAt(end--)){
                return false;
            }
        }
        return true;
    }

}
//https://leetcode.com/problems/palindrome-partitioning/