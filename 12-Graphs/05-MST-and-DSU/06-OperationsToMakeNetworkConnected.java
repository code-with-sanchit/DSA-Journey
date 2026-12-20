/**
 * Problem: Find minimum cable moves needed to connect all N computers (or -1 if impossible)
 * Difficulty: Medium
 * Pattern: Union-Find Extra Edges
 * Approach: Need at least N - 1 edges total; answer is (components - 1) if extraEdges >= components - 1.
 * TC: O(E * alpha(N))
 * SC: O(N)
 */

class OperationsToMakeNetworkConnected {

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

    static int makeConnected(int n, int[][] connections) {
        if (n <= 1) return 0;
        if (connections == null || connections.length < n - 1) return -1;
        DSU dsu = new DSU(n);
        int extra = 0;
        for (int[] c : connections) {
            if (!dsu.unionBySize(c[0], c[1])) extra++;
        }
        int comps = 0;
        for (int i = 0; i < n; i++) if (dsu.find(i) == i) comps++;
        int needed = comps - 1;
        return (extra >= needed) ? needed : -1;
    }

    public static void main(String[] args) {
        System.out.println(makeConnected(4, new int[][]{{0,1},{0,2},{1,2}}));
        System.out.println(makeConnected(6, new int[][]{{0,1},{0,2},{0,3},{1,2},{1,3}}));
        System.out.println(makeConnected(6, new int[][]{{0,1},{0,2},{0,3},{1,2}}));
    }
}
