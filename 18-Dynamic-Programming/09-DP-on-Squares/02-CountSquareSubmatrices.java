/**
 * Problem: Count total square submatrices containing all 1s
 * Difficulty: Medium
 * Pattern: 2D Square DP
 * Approach: dp[r][c] equals side length of largest all-1 square ending at (r, c), summed across grid.
 * TC: O(M * N)
 * SC: O(M * N)
 */

class CountSquareSubmatrices {

    static int countSquares(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int m = matrix.length, n = matrix[0].length;
        int[][] dp = new int[m][n];
        int total = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (matrix[r][c] == 1) {
                    if (r == 0 || c == 0) {
                        dp[r][c] = 1;
                    } else {
                        dp[r][c] = 1 + Math.min(dp[r - 1][c - 1], Math.min(dp[r - 1][c], dp[r][c - 1]));
                    }
                    total += dp[r][c];
                }
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(countSquares(new int[][]{{0,1,1,1},{1,1,1,1},{0,1,1,1}}));
        System.out.println(countSquares(new int[][]{{1,0,1},{1,1,0},{1,1,0}}));
    }
}
