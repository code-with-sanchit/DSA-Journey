/**
 * Problem: Find shortest 4-directional path length from src to dst in a binary maze (1=open, 0=blocked)
 * Difficulty: Medium
 * Pattern: Grid BFS
 * Approach: All steps have unit cost, so BFS guarantees shortest path on first arrival at destination.
 * TC: O(M * N)
 * SC: O(M * N)
 */

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class ShortestDistanceInBinaryMaze {

    static int shortestDistance(int[][] grid, int[] src, int[] dst) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return -1;
        if (grid[src[0]][src[1]] == 0 || grid[dst[0]][dst[1]] == 0) return -1;
        int m = grid.length, n = grid[0].length;
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, -1);
        Queue<int[]> q = new LinkedList<>();
        dist[src[0]][src[1]] = 0;
        q.offer(new int[]{src[0], src[1]});
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1];
            if (r == dst[0] && c == dst[1]) return dist[r][c];
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k], nc = c + dc[k];
                if (nr >= 0 && nc >= 0 && nr < m && nc < n && grid[nr][nc] == 1 && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[r][c] + 1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] g = {{1,1,1,1},{1,1,0,1},{1,1,1,1},{1,1,0,0}};
        System.out.println(shortestDistance(g, new int[]{0, 1}, new int[]{2, 2}));
        System.out.println(shortestDistance(g, new int[]{0, 0}, new int[]{3, 3}));
    }
}
