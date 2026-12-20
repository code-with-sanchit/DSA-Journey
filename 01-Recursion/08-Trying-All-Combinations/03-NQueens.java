/**
 * Problem: Place n queens on an n x n chessboard so no two attack each other
 * Difficulty: Hard
 * Pattern: Backtracking with Hashing
 * Approach: Check row and diagonals by scanning leftwards for brute, or track attacks in boolean arrays for O(1) check.
 * TC: O(N!)
 * SC: O(N^2) for board
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class NQueens {

    // Brute safety check: scan row and both left diagonals
    static boolean isSafe(char[][] board, int row, int col, int n) {
        for (int c = 0; c < col; c++) {
            if (board[row][c] == 'Q') {
                return false;
            }
        }
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        for (int r = row + 1, c = col - 1; r < n && c >= 0; r++, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        return true;
    }

    static List<String> buildBoard(char[][] board) {
        List<String> rows = new ArrayList<>();
        for (char[] row : board) {
            rows.add(new String(row));
        }
        return rows;
    }

    static void solveBruteRec(int col, int n, char[][] board, List<List<String>> res) {
        if (col == n) {
            res.add(buildBoard(board));
            return;
        }
        for (int row = 0; row < n; row++) {
            if (isSafe(board, row, col, n)) {
                board[row][col] = 'Q';
                solveBruteRec(col + 1, n, board, res);
                board[row][col] = '.';
            }
        }
    }

    static List<List<String>> solveNQueensBrute(int n) {
        List<List<String>> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
        solveBruteRec(0, n, board, res);
        return res;
    }
}
