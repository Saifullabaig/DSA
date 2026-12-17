/**
 * Problem: Sudoku Solver (https://leetcode.com/problems/sudoku-solver/)
 * Approach: Backtracking: find the next empty cell, try digits 1-9 that are valid for its row,
 *           column and 3x3 box, recurse, and undo when the recursion fails. If no digit fits,
 *           return false so the caller tries its next option.
 * Time: O(9^m) for m empty cells in the worst case  Space: O(m) recursion
 */
class Solution {
    public void solveSudoku(char[][] board) {
        if(board == null || board.length == 0){
            return;
        }
        solve(board);
    }

    private boolean solve(char[][] board){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j] == '.'){
                    for(char c='1';c<='9';c++){
                        if(isValid(board, i, j, c)){
                            board[i][j] = c;
                            if(solve(board)){
                                return true;
                            }else{
                                board[i][j] = '.';
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(char[][] board, int row, int col, char c){
        for(int i=0;i<9;i++){
            if(board[i][col] != '.' && board[i][col] == c)
                return false;
            if(board[row][i] != '.' && board[row][i] == c)
                return false;
            // i/3 and i%3 walk the 9 cells of the 3x3 box containing (row, col)
            if(board[3*(row/3) + i/3][3*(col/3)+i%3] != '.' &&
                board[3*(row/3) + i/3][3*(col/3) + i%3] == c)
                    return false;
        }
        return true;
    }
}
//https://leetcode.com/problems/sudoku-solver/