/**
 * Problem: Find minimum path sum from top-left to bottom-right moving only right or down
 * Difficulty: Medium
 * Pattern: Space-Optimized Grid DP
 * Approach: Reuse a 1D row updating dp[c] = grid[r][c] + min(dp[c], dp[c-1]).
 * TC: O(M * N)
 * SC: O(N)
 */

class MinimumPathSumInGrid {

    static int minPathSum(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        for (int c = 1; c < n; c++) dp[c] = dp[c - 1] + grid[0][c];
        for (int r = 1; r < m; r++) {
            dp[0] += grid[r][0];
            for (int c = 1; c < n; c++) {
                dp[c] = grid[r][c] + Math.min(dp[c], dp[c - 1]);
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(minPathSum(new int[][]{{1,3,1},{1,5,1},{4,2,1}}));
        System.out.println(minPathSum(new int[][]{{1,2,3},{4,5,6}}));
    }
}
