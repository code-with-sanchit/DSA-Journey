/**
 * Problem: For every cell in a binary matrix, find Manhattan distance to the nearest 1
 * Difficulty: Medium
 * Pattern: Multi-Source BFS
 * Approach: Enqueue all cells holding 1 with distance 0 and expand wave across 4 directions.
 * TC: O(M * N)
 * SC: O(M * N)
 */

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class DistanceOfNearestCellHavingOne {

    static int[][] nearestOne(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return new int[0][0];
        int m = grid.length, n = grid[0].length;
        int[][] dist = new int[m][n];
        boolean[][] vis = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    vis[r][c] = true;
                    q.offer(new int[]{r, c, 0});
                }
            }
        }
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            dist[cur[0]][cur[1]] = cur[2];
            for (int k = 0; k < 4; k++) {
                int nr = cur[0] + dr[k], nc = cur[1] + dc[k];
                if (nr >= 0 && nc >= 0 && nr < m && nc < n && !vis[nr][nc]) {
                    vis[nr][nc] = true;
                    q.offer(new int[]{nr, nc, cur[2] + 1});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] g = {{0, 0, 0}, {0, 1, 0}, {1, 0, 1}};
        System.out.println(Arrays.deepToString(nearestOne(g)));
        System.out.println(Arrays.deepToString(nearestOne(new int[][]{{1, 0}})));
    }
}
