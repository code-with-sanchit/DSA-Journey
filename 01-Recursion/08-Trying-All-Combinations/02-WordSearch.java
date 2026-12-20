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

    // Optimal: mark visited cell temporarily in place to avoid extra matrix
    static boolean dfsInPlace(char[][] board, String word, int r, int c, int idx) {
        if (idx == word.length()) {
            return true;
        }
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
            return false;
        }
        if (board[r][c] != word.charAt(idx)) {
            return false;
        }
        char saved = board[r][c];
        board[r][c] = '#';
        boolean found = dfsInPlace(board, word, r + 1, c, idx + 1)
                || dfsInPlace(board, word, r - 1, c, idx + 1)
                || dfsInPlace(board, word, r, c + 1, idx + 1)
                || dfsInPlace(board, word, r, c - 1, idx + 1);
        board[r][c] = saved;
        return found;
    }

    static boolean existOptimal(char[][] board, String word) {
        if (board == null || board.length == 0 || word == null || word.isEmpty()) {
            return false;
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfsInPlace(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        System.out.println("ABCCED: " + existVisited(board, "ABCCED"));
        System.out.println("SEE: " + existOptimal(board, "SEE"));
        System.out.println("ABCB: " + existOptimal(board, "ABCB"));
    }
}
