/**
 * Problem: Count land cells (1) from which you cannot walk off the grid boundary
 * Difficulty: Medium
 * Pattern: Boundary Flood-Fill
 * Approach: Flood-fill from every boundary land cell marking reachable land, then count remaining unvisited 1s.
 * TC: O(M * N)
 * SC: O(M * N)
 */

class NumberOfEnclaves {

    static void dfs(int[][] grid, boolean[][] vis, int r, int c) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return;
        if (vis[r][c] || grid[r][c] == 0) return;
        vis[r][c] = true;
        dfs(grid, vis, r + 1, c);
        dfs(grid, vis, r - 1, c);
        dfs(grid, vis, r, c + 1);
        dfs(grid, vis, r, c - 1);
    }

    static int numEnclaves(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        for (int c = 0; c < n; c++) {
            dfs(grid, vis, 0, c);
            dfs(grid, vis, m - 1, c);
        }
        for (int r = 0; r < m; r++) {
            dfs(grid, vis, r, 0);
            dfs(grid, vis, r, n - 1);
        }
        int count = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1 && !vis[r][c]) count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numEnclaves(new int[][]{{0,0,0,0},{1,0,1,0},{0,1,1,0},{0,0,0,0}}));
        System.out.println(numEnclaves(new int[][]{{0,1,1,0},{0,0,1,0},{0,0,1,0},{0,0,0,0}}));
    }
}
