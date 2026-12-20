/**
 * Problem: Count distinct island shapes (identical under translation) in a binary grid
 * Difficulty: Medium
 * Pattern: Grid DFS + Shape Normalization
 * Approach: Record relative coordinates (r - baseR, c - baseC) during DFS and store shapes in a HashSet.
 * TC: O(M * N)
 * SC: O(M * N)
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class NumberOfDistinctIslands {

    static void dfs(int[][] grid, boolean[][] vis, int r, int c, int br, int bc, List<String> shape) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return;
        if (vis[r][c] || grid[r][c] == 0) return;
        vis[r][c] = true;
        shape.add((r - br) + ":" + (c - bc));
        dfs(grid, vis, r + 1, c, br, bc, shape);
        dfs(grid, vis, r - 1, c, br, bc, shape);
        dfs(grid, vis, r, c + 1, br, bc, shape);
        dfs(grid, vis, r, c - 1, br, bc, shape);
    }

    static int countDistinctIslands(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        Set<List<String>> shapes = new HashSet<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1 && !vis[r][c]) {
                    List<String> shape = new ArrayList<>();
                    dfs(grid, vis, r, c, r, c, shape);
                    shapes.add(shape);
                }
            }
        }
        return shapes.size();
    }

    public static void main(String[] args) {
        int[][] g = {
            {1, 1, 0, 1, 1},
            {1, 0, 0, 0, 0},
            {0, 0, 0, 0, 1},
            {1, 1, 0, 1, 1}
        };
        System.out.println(countDistinctIslands(g));
    }
}
