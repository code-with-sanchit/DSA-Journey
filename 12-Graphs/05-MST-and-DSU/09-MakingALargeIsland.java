/**
 * Problem: Flip at most one 0 to 1 in an N x N binary grid to maximize island size
 * Difficulty: Hard
 * Pattern: Union-Find Component Sizes
 * Approach: Union all existing land cells, then test each 0 cell summing unique neighboring component sizes + 1.
 * TC: O(N^2 * alpha(N^2))
 * SC: O(N^2)
 */

import java.util.HashSet;
import java.util.Set;

class MakingALargeIsland {

    static class DSU {
        int[] parent, rank, size;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }
        boolean unionBySize(int a, int b) {
            int pa = find(a), pb = find(b);
            if (pa == pb) return false;
            if (size[pa] < size[pb]) {
                parent[pa] = pb;
                size[pb] += size[pa];
            } else {
                parent[pb] = pa;
                size[pa] += size[pb];
            }
            return true;
        }
    }

    static int largestIsland(int[][] grid) {
        int n = grid.length;
        DSU dsu = new DSU(n * n);
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) continue;
                int id = r * n + c;
                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k], nc = c + dc[k];
                    if (nr >= 0 && nc >= 0 && nr < n && nc < n && grid[nr][nc] == 1) {
                        dsu.unionBySize(id, nr * n + nc);
                    }
                }
            }
        }
        int best = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    best = Math.max(best, dsu.size[dsu.find(r * n + c)]);
                    continue;
                }
                Set<Integer> roots = new HashSet<>();
                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k], nc = c + dc[k];
                    if (nr >= 0 && nc >= 0 && nr < n && nc < n && grid[nr][nc] == 1) {
                        roots.add(dsu.find(nr * n + nc));
                    }
                }
                int sum = 1;
                for (int root : roots) sum += dsu.size[root];
                best = Math.max(best, sum);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(largestIsland(new int[][]{{1, 0}, {0, 1}}));
        System.out.println(largestIsland(new int[][]{{1, 1}, {1, 0}}));
        System.out.println(largestIsland(new int[][]{{1, 1}, {1, 1}}));
    }
}
