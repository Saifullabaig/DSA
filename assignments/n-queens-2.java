/**
 * Problem: N-Queens II (https://leetcode.com/problems/n-queens-ii/)
 * Approach: Same backtracking as N-Queens: place one queen per column, trying each row, and check
 *           only the directions that can already hold queens (left along the row and the two left
 *           diagonals). Every complete board is built and stored, and the count of boards is
 *           returned (a counter would avoid building the boards).
 * Time: O(n! * n)  Space: O(n^2) for the board plus the stored boards
 */
class Solution {
    public int totalNQueens(int n) {
        char[][] board = new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j] = '.';
            }
        }
        List<List<String>> res = new ArrayList<>();
        dfs(0, board, res);
        return res.size();
    }

    void dfs(int col, char[][] board, List<List<String>> res){
        if(col == board.length){
            res.add(construct(board));
            return;
        }
        for(int row=0; row<board.length; row++){
            if(validate(board, row, col)){
                board[row][col] = 'Q';
                dfs(col+1, board, res);
                board[row][col] = '.';
            }
        }
    }
    
    boolean validate(char[][] board, int row, int col){
        int dupRow = row;
        int dupCol = col;
        while(row>=0 && col>=0){
            if(board[row][col] == 'Q'){
                return false;
            }
            row--;
            col--;
        }
        row = dupRow;
        col = dupCol;
        while(col>=0){
            if(board[row][col] == 'Q'){
                return false;
            }
            col--;
        }
        row = dupRow;
        col = dupCol;
        while(row<board.length && col>=0){
            if(board[row][col] == 'Q'){
                return false;
            }
            row++;
            col--;
        }
        return true;
    }

    List<String> construct(char[][] board) {
        List<String> res = new LinkedList<String>();
        for (int i = 0; i < board.length; i++) {
            String s = new String(board[i]);
            res.add(s);
        }
        return res;
    }

}