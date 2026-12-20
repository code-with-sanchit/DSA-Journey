/**
 * Problem: Track number of islands online after each cell becomes land
 * Difficulty: Hard
 * Pattern: Online Union-Find on Grid
 * Approach: Increment count on new land cell and decrement each time it unions with an adjacent land component.
 * TC: O(K * alpha(M * N))
 * SC: O(M * N)
 */

import java.util.ArrayList;
import java.util.List;

class NumberOfIslandsII {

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

    static List<Integer> numIslands2(int m, int n, int[][] positions) {
        List<Integer> res = new ArrayList<>();
        DSU dsu = new DSU(m * n);
        boolean[][] land = new boolean[m][n];
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        int count = 0;
        for (int[] p : positions) {
            int r = p[0], c = p[1];
            if (land[r][c]) {
                res.add(count);
                continue;
            }
            land[r][c] = true;
            count++;
            int id = r * n + c;
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k], nc = c + dc[k];
                if (nr >= 0 && nc >= 0 && nr < m && nc < n && land[nr][nc]) {
                    if (dsu.unionBySize(id, nr * n + nc)) count--;
                }
            }
            res.add(count);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(numIslands2(4, 5, new int[][]{{1,1},{0,1},{3,3},{3,4}}));
        System.out.println(numIslands2(2, 2, new int[][]{{0,0},{0,1},{1,0},{1,1}}));
    }
}
