/**
 * Problem: Demonstrate core Minimum Spanning Tree properties (V - 1 edges, no cycles, min weight)
 * Difficulty: Easy
 * Pattern: MST Fundamentals
 * Approach: Check if a given edge subset forms a valid spanning tree using Union-Find.
 * TC: O(E * alpha(V))
 * SC: O(V)
 */

class MSTTheory {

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

    static boolean isSpanningTree(int v, int[][] edges) {
        if (v <= 0 || edges == null || edges.length != v - 1) return false;
        DSU dsu = new DSU(v);
        int components = v;
        for (int[] e : edges) {
            if (!dsu.unionBySize(e[0], e[1])) return false;
            components--;
        }
        return components == 1;
    }

    public static void main(String[] args) {
        System.out.println(isSpanningTree(4, new int[][]{{0,1},{1,2},{2,3}}));
        System.out.println(isSpanningTree(4, new int[][]{{0,1},{1,2},{2,0}}));
        System.out.println(isSpanningTree(4, new int[][]{{0,1},{2,3}}));
    }
}
