/**
 * Problem: Flip all 'O' regions completely surrounded by 'X' into 'X'
 * Difficulty: Medium
 * Pattern: Boundary Flood-Fill DFS
 * Approach: Mark all 'O' cells reachable from matrix borders; flip remaining unmarked 'O' cells to 'X'.
 * TC: O(M * N)
 * SC: O(M * N)
 */

import java.util.Arrays;

class SurroundedRegions {

    static void dfs(char[][] board, boolean[][] safe, int r, int c) {
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) return;
        if (safe[r][c] || board[r][c] != 'O') return;
        safe[r][c] = true;
        dfs(board, safe, r + 1, c);
        dfs(board, safe, r - 1, c);
        dfs(board, safe, r, c + 1);
        dfs(board, safe, r, c - 1);
    }

    static void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) return;
        int m = board.length, n = board[0].length;
        boolean[][] safe = new boolean[m][n];
        for (int c = 0; c < n; c++) {
            dfs(board, safe, 0, c);
            dfs(board, safe, m - 1, c);
        }
        for (int r = 0; r < m; r++) {
            dfs(board, safe, r, 0);
            dfs(board, safe, r, n - 1);
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O' && !safe[r][c]) board[r][c] = 'X';
            }
        }
    }

    public static void main(String[] args) {
        char[][] b = {
            {'X','X','X','X'},
            {'X','O','O','X'},
            {'X','X','O','X'},
            {'X','O','X','X'}
        };
        solve(b);
        System.out.println(Arrays.deepToString(b));
    }
}
