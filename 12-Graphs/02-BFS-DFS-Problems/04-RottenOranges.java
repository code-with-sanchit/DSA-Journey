/**
 * Problem: Find minimum minutes until all fresh oranges rot (2=rotten, 1=fresh, 0=empty) or -1
 * Difficulty: Medium
 * Pattern: Multi-Source BFS
 * Approach: Enqueue all initially rotten oranges at time 0 and spread rot level by level counting fresh remaining.
 * TC: O(M * N)
 * SC: O(M * N)
 */

import java.util.LinkedList;
import java.util.Queue;

class RottenOranges {

    static int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        int[][] g = new int[m][n];
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                g[r][c] = grid[r][c];
                if (g[r][c] == 2) q.offer(new int[]{r, c});
                else if (g[r][c] == 1) fresh++;
            }
        }
        int minutes = 0;
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        while (!q.isEmpty() && fresh > 0) {
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                int[] cur = q.poll();
                for (int k = 0; k < 4; k++) {
                    int nr = cur[0] + dr[k], nc = cur[1] + dc[k];
                    if (nr >= 0 && nc >= 0 && nr < m && nc < n && g[nr][nc] == 1) {
                        g[nr][nc] = 2;
                        fresh--;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
            minutes++;
        }
        return (fresh == 0) ? minutes : -1;
    }

    public static void main(String[] args) {
        System.out.println(orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
        System.out.println(orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
        System.out.println(orangesRotting(new int[][]{{0, 2}}));
    }
}
