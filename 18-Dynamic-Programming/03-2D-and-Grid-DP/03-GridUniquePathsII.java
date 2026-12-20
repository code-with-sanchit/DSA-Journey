/**
 * Problem: Count unique paths in a grid with obstacles (1=blocked, 0=open)
 * Difficulty: Medium
 * Pattern: Space-Optimized Grid DP
 * Approach: Update a single 1D row setting dp[c] = 0 whenever grid[r][c] == 1.
 * TC: O(M * N)
 * SC: O(N)
 */

class GridUniquePathsII {

    static int uniquePathsWithObstacles(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0 || grid[0][0] == 1) return 0;
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = 1;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) dp[c] = 0;
                else if (c > 0) dp[c] += dp[c - 1];
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(uniquePathsWithObstacles(new int[][]{{0,0,0},{0,1,0},{0,0,0}}));
        System.out.println(uniquePathsWithObstacles(new int[][]{{0,1},{0,0}}));
    }
}
