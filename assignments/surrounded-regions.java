/**
 * Problem: Surrounded Regions (https://leetcode.com/problems/surrounded-regions/)
 * Approach: Start DFS from every border cell and temporarily mark each reachable 'O' as '*' (it
 *           cannot be captured). Then flip remaining 'O's to 'X' and restore the '*' cells to 'O'.
 * Time: O(m * n)  Space: O(m * n) recursion in the worst case
 */
class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        if (m == 0 || n == 0) return;

        for(int i=0;i<m;i++){
            dfs(board, i, 0);
            dfs(board, i, n-1);
        }
        for(int j=0;j<n;j++){
            dfs(board, 0, j);
            dfs(board, m-1, j);
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                if(board[i][j] == '*'){
                    board[i][j] = 'O';
                }
            }
        }
    }
    private void dfs(char[][] board, int i, int j){
        if(i<0 || i>=board.length || j<0 || j>=board[0].length) return;
        if(board[i][j] == 'X' || board[i][j] == '*') return;
        board[i][j] = '*';
        dfs(board, i-1, j);
        dfs(board, i+1, j);
        dfs(board, i, j-1);
        dfs(board, i, j+1);
    }
}
//https://leetcode.com/problems/surrounded-regions/