/**
 * Problem: Count number of connected provinces using Disjoint Set Union
 * Difficulty: Medium
 * Pattern: Union-Find Components
 * Approach: Union connected pairs from adjacency matrix and count roots with parent[i] == i.
 * TC: O(N^2 * alpha(N))
 * SC: O(N)
 */

class NumberOfProvincesDSU {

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

    static int findCircleNum(int[][] isConnected) {
        if (isConnected == null || isConnected.length == 0) return 0;
        int n = isConnected.length;
        DSU dsu = new DSU(n);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) dsu.unionBySize(i, j);
            }
        }
        int provinces = 0;
        for (int i = 0; i < n; i++) if (dsu.find(i) == i) provinces++;
        return provinces;
    }

    public static void main(String[] args) {
        System.out.println(findCircleNum(new int[][]{{1,1,0},{1,1,0},{0,0,1}}));
        System.out.println(findCircleNum(new int[][]{{1,0,0},{0,1,0},{0,0,1}}));
    }
}
