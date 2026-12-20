/**
 * Problem: Find all critical connections (bridges) in an undirected graph using Tarjan's algorithm
 * Difficulty: Hard
 * Pattern: Tarjan's Discovery / Low-Link DFS
 * Approach: Track insertion time tin[] and earliest reachable time low[]; edge (u, v) is a bridge when low[v] > tin[u].
 * TC: O(V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class BridgesInGraph {

    static void dfs(int u, int parent, List<List<Integer>> adj, boolean[] vis,
                    int[] tin, int[] low, int[] timer, List<List<Integer>> bridges) {
        vis[u] = true;
        tin[u] = low[u] = timer[0]++;
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            if (!vis[v]) {
                dfs(v, u, adj, vis, tin, low, timer, bridges);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > tin[u]) bridges.add(Arrays.asList(u, v));
            } else {
                low[u] = Math.min(low[u], tin[v]);
            }
        }
    }

    static List<List<Integer>> criticalConnections(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        List<List<Integer>> bridges = new ArrayList<>();
        dfs(0, -1, adj, new boolean[n], new int[n], new int[n], new int[]{0}, bridges);
        return bridges;
    }

    public static void main(String[] args) {
        System.out.println(criticalConnections(4, new int[][]{{0,1},{1,2},{2,0},{1,3}}));
    }
}
