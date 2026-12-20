/**
 * Problem: Count islands of connected '1's (4-directional) in a 2D binary grid
 * Difficulty: Medium
 * Pattern: Grid DFS / BFS
 * Approach: For every unvisited land cell, flood-fill its entire island and increment count.
 * TC: O(M * N)
 * SC: O(M * N)
 */

class NumberOfIslands {

    static void dfs(char[][] grid, boolean[][] vis, int r, int c) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return;
        if (vis[r][c] || grid[r][c] != '1') return;
        vis[r][c] = true;
        dfs(grid, vis, r + 1, c);
        dfs(grid, vis, r - 1, c);
        dfs(grid, vis, r, c + 1);
        dfs(grid, vis, r, c - 1);
    }

    static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int m = grid.length, n = grid[0].length, count = 0;
        boolean[][] vis = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == '1' && !vis[r][c]) {
                    dfs(grid, vis, r, c);
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        char[][] g = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        System.out.println(numIslands(g));
        System.out.println(numIslands(new char[][]{{'0','0'},{'0','0'}}));
    }
}
