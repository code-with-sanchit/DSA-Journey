/**
 * Problem: Find all articulation points (cut vertices) in an undirected graph
 * Difficulty: Hard
 * Pattern: Tarjan's Discovery / Low-Link DFS
 * Approach: Non-root u is articulation point if some child v has low[v] >= tin[u]; root if it has > 1 DFS child.
 * TC: O(V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.List;

class ArticulationPoint {

    static void dfs(int u, int parent, List<List<Integer>> adj, boolean[] vis,
                    int[] tin, int[] low, int[] timer, boolean[] mark) {
        vis[u] = true;
        tin[u] = low[u] = timer[0]++;
        int children = 0;
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            if (!vis[v]) {
                dfs(v, u, adj, vis, tin, low, timer, mark);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] >= tin[u] && parent != -1) mark[u] = true;
                children++;
            } else {
                low[u] = Math.min(low[u], tin[v]);
            }
        }
        if (parent == -1 && children > 1) mark[u] = true;
    }

    static List<Integer> articulationPoints(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        boolean[] vis = new boolean[n], mark = new boolean[n];
        int[] tin = new int[n], low = new int[n], timer = {0};
        for (int i = 0; i < n; i++) {
            if (!vis[i]) dfs(i, -1, adj, vis, tin, low, timer, mark);
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) if (mark[i]) res.add(i);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(articulationPoints(5, new int[][]{{0,1},{1,4},{2,3},{2,4},{3,4}}));
    }
}
