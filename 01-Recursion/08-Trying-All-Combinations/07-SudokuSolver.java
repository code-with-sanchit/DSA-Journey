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
}
