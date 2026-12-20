/**
 * Problem: Maximum number of stones removable when a stone can be removed if another shares its row or col
 * Difficulty: Medium
 * Pattern: Union-Find Row/Column Bipartite Linking
 * Approach: Union row index with (col + offset) for each stone; answer is totalStones - uniqueActiveComponents.
 * TC: O(N * alpha(N))
 * SC: O(N)
 */

import java.util.HashSet;
import java.util.Set;

class MostStonesRemoved {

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

    static int removeStones(int[][] stones) {
        if (stones == null || stones.length == 0) return 0;
        int maxRow = 0, maxCol = 0;
        for (int[] s : stones) {
            maxRow = Math.max(maxRow, s[0]);
            maxCol = Math.max(maxCol, s[1]);
        }
        int offset = maxRow + 1;
        DSU dsu = new DSU(offset + maxCol + 1);
        Set<Integer> used = new HashSet<>();
        for (int[] s : stones) {
            int r = s[0], c = s[1] + offset;
            dsu.unionBySize(r, c);
            used.add(r);
            used.add(c);
        }
        int comps = 0;
        for (int node : used) {
            if (dsu.find(node) == node) comps++;
        }
        return stones.length - comps;
    }

    public static void main(String[] args) {
        System.out.println(removeStones(new int[][]{{0,0},{0,1},{1,0},{1,2},{2,1},{2,2}}));
        System.out.println(removeStones(new int[][]{{0,0},{0,2},{1,1},{2,0},{2,2}}));
    }
}
