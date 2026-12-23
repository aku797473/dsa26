class Solution {

    public void solveSudoku(char[][] board) {
        solve(board);
    }

    private boolean solve(char[][] board) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                // empty cell
                if (board[row][col] == '.') {

                    // try 1 to 9
                    for (char c = '1'; c <= '9'; c++) {

                        if (isValid(board, row, col, c)) {

                            board[row][col] = c;

                            // recurse
                            if (solve(board)) {
                                return true;
                            }

                            // backtrack
                            board[row][col] = '.';
                        }
                    }

                    // no valid number found
                    return false;
                }
            }
        }

        // sudoku solved
        return true;
    }

    private boolean isValid(char[][] board, int row, int col, char c) {

        for (int i = 0; i < 9; i++) {

            // check row
            if (board[row][i] == c) {
                return false;
            }

            // check column
            if (board[i][col] == c) {
                return false;
            }

            // check 3x3 box
            int subRow = 3 * (row / 3) + i / 3;
            int subCol = 3 * (col / 3) + i % 3;

            if (board[subRow][subCol] == c) {
                return false;
            }
        }

        return true;
    }
}