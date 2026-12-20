/**
 * Problem: Detect a cycle in an undirected graph using DFS
 * Difficulty: Medium
 * Pattern: DFS with Parent Tracking
 * Approach: Recurse carrying parent node; hitting an already visited neighbor != parent indicates a cycle.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.List;

class CycleDetectionUndirectedDFS {

    static boolean dfs(int u, int parent, List<List<Integer>> adj, boolean[] vis) {
        vis[u] = true;
        for (int v : adj.get(u)) {
            if (!vis[v]) {
                if (dfs(v, u, adj, vis)) return true;
            } else if (v != parent) {
                return true;
            }
        }
        return false;
    }

    static boolean hasCycle(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        boolean[] vis = new boolean[v];
        for (int i = 0; i < v; i++) {
            if (!vis[i] && dfs(i, -1, adj, vis)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}));
        System.out.println(hasCycle(3, new int[][]{{0, 1}, {1, 2}}));
    }
}
