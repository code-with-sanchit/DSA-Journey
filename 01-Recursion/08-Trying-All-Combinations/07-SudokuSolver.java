/**
 * Problem: Solve a 9x9 Sudoku puzzle in place
 * Difficulty: Hard
 * Pattern: Backtracking
 * Approach: Scan empty cells and validate row/col/box each try as brute, or use boolean lookup tables for O(1) checks.
 * TC: O(9^E) where E is number of empty cells
 * SC: O(E) recursion stack
 */

import java.util.Arrays;

class SudokuSolver {

    // Brute: check row, column, and 3x3 box on every placement attempt
    static boolean isValid(char[][] board, int r, int c, char ch) {
        for (int i = 0; i < 9; i++) {
            if (board[r][i] == ch || board[i][c] == ch) {
                return false;
            }
            int br = 3 * (r / 3) + i / 3;
            int bc = 3 * (c / 3) + i % 3;
            if (board[br][bc] == ch) {
                return false;
            }
        }
        return true;
    }

    static boolean solveBrute(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    for (char ch = '1'; ch <= '9'; ch++) {
                        if (isValid(board, r, c, ch)) {
                            board[r][c] = ch;
                            if (solveBrute(board)) {
                                return true;
                            }
                            board[r][c] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    // Optimal: track used digits per row, column, and 3x3 box for O(1) checks
    static boolean solveFast(char[][] board, int pos, boolean[][] rows, boolean[][] cols, boolean[][] boxes) {
        while (pos < 81 && board[pos / 9][pos % 9] != '.') {
            pos++;
        }
        if (pos == 81) {
            return true;
        }
        int r = pos / 9;
        int c = pos % 9;
        int b = (r / 3) * 3 + (c / 3);
        for (int d = 0; d < 9; d++) {
            if (!rows[r][d] && !cols[c][d] && !boxes[b][d]) {
                board[r][c] = (char) ('1' + d);
                rows[r][d] = cols[c][d] = boxes[b][d] = true;
                if (solveFast(board, pos + 1, rows, cols, boxes)) {
                    return true;
                }
                board[r][c] = '.';
                rows[r][d] = cols[c][d] = boxes[b][d] = false;
            }
        }
        return false;
    }

    static void solveOptimal(char[][] board) {
        if (board == null || board.length != 9) {
            return;
        }
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int d = board[r][c] - '1';
                    int b = (r / 3) * 3 + (c / 3);
                    rows[r][d] = cols[c][d] = boxes[b][d] = true;
                }
            }
        }
        solveFast(board, 0, rows, cols, boxes);
    }

    public static void main(String[] args) {
        char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        solveOptimal(board);
        System.out.println("row 0: " + Arrays.toString(board[0]));
        System.out.println("row 8: " + Arrays.toString(board[8]));
    }
}
