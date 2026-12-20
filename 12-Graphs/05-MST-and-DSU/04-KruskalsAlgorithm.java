/**
 * Problem: Compute Minimum Spanning Tree weight using Kruskal's algorithm and DSU
 * Difficulty: Medium
 * Pattern: Sort Edges + Union-Find
 * Approach: Sort edges by ascending weight and include each edge that connects two separate components.
 * TC: O(E log E)
 * SC: O(V + E)
 */

import java.util.Arrays;
import java.util.Comparator;

class KruskalsAlgorithm {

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

    static int mstWeight(int v, int[][] edges) {
        int[][] copy = new int[edges.length][3];
        for (int i = 0; i < edges.length; i++) copy[i] = Arrays.copyOf(edges[i], 3);
        Arrays.sort(copy, Comparator.comparingInt(e -> e[2]));
        DSU dsu = new DSU(v);
        int total = 0;
        for (int[] e : copy) {
            if (dsu.unionBySize(e[0], e[1])) {
                total += e[2];
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(mstWeight(3, new int[][]{{0,1,5},{1,2,3},{0,2,1}}));
        System.out.println(mstWeight(5, new int[][]{{0,1,2},{0,3,6},{1,2,3},{1,3,8},{1,4,5},{2,4,7}}));
    }
}
