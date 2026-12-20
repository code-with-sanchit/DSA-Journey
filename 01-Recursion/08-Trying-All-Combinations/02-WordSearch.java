/**
 * Problem: Check if a word exists in a 2D character grid moving horizontally or vertically
 * Difficulty: Medium
 * Pattern: Grid DFS Backtracking
 * Approach: Start DFS from matching cells; use a visited grid first, then mark cells in place to save memory.
 * TC: O(M * N * 4^L) where L is word length
 * SC: O(M * N + L) with visited array, O(L) in-place
 */

class WordSearch {

    // Brute: DFS with separate boolean visited matrix
    static boolean dfsVisited(char[][] board, String word, int r, int c, int idx, boolean[][] vis) {
        if (idx == word.length()) {
            return true;
        }
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
            return false;
        }
        if (vis[r][c] || board[r][c] != word.charAt(idx)) {
            return false;
        }
        vis[r][c] = true;
        boolean found = dfsVisited(board, word, r + 1, c, idx + 1, vis)
                || dfsVisited(board, word, r - 1, c, idx + 1, vis)
                || dfsVisited(board, word, r, c + 1, idx + 1, vis)
                || dfsVisited(board, word, r, c - 1, idx + 1, vis);
        vis[r][c] = false;
        return found;
    }

    static boolean existVisited(char[][] board, String word) {
        if (board == null || board.length == 0 || word == null || word.isEmpty()) {
            return false;
        }
        int m = board.length;
        int n = board[0].length;
        boolean[][] vis = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfsVisited(board, word, i, j, 0, vis)) {
                    return true;
                }
            }
        }
        return false;
    }
}
