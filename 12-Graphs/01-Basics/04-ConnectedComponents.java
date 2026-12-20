/**
 * Problem: Count connected components in an undirected graph
 * Difficulty: Easy
 * Pattern: DFS / BFS Graph Traversal
 * Approach: Launch DFS from every unvisited node and increment component count.
 * TC: O(V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.List;

class ConnectedComponents {

    static void dfs(int u, List<List<Integer>> adj, boolean[] vis) {
        vis[u] = true;
        for (int v : adj.get(u)) {
            if (!vis[v]) dfs(v, adj, vis);
        }
    }

    static int countComponents(int n, int[][] edges) {
        if (n <= 0) return 0;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        if (edges != null) {
            for (int[] e : edges) {
                adj.get(e[0]).add(e[1]);
                adj.get(e[1]).add(e[0]);
            }
        }
        boolean[] vis = new boolean[n];
        int comps = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                dfs(i, adj, vis);
                comps++;
            }
        }
        return comps;
    }

    public static void main(String[] args) {
        System.out.println(countComponents(5, new int[][]{{0, 1}, {1, 2}, {3, 4}}));
        System.out.println(countComponents(4, new int[0][0]));
        System.out.println(countComponents(3, new int[][]{{0, 1}, {1, 2}}));
    }
}
