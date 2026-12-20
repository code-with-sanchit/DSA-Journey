/**
 * Problem: Find shortest paths from source in a weighted Directed Acyclic Graph
 * Difficulty: Medium
 * Pattern: Topological Sort Relaxation
 * Approach: Compute topological order via DFS, then relax outgoing edges strictly in topo order.
 * TC: O(V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

class ShortestPathInDAG {

    static void dfs(int u, List<List<int[]>> adj, boolean[] vis, Stack<Integer> st) {
        vis[u] = true;
        for (int[] e : adj.get(u)) {
            if (!vis[e[0]]) dfs(e[0], adj, vis, st);
        }
        st.push(u);
    }

    static int[] shortestPath(int v, int[][] edges, int src) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) adj.get(e[0]).add(new int[]{e[1], e[2]});
        boolean[] vis = new boolean[v];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < v; i++) if (!vis[i]) dfs(i, adj, vis, st);
        int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[v];
        Arrays.fill(dist, INF);
        dist[src] = 0;
        while (!st.isEmpty()) {
            int u = st.pop();
            if (dist[u] == INF) continue;
            for (int[] e : adj.get(u)) {
                if (dist[u] + e[1] < dist[e[0]]) {
                    dist[e[0]] = dist[u] + e[1];
                }
            }
        }
        for (int i = 0; i < v; i++) if (dist[i] == INF) dist[i] = -1;
        return dist;
    }

    public static void main(String[] args) {
        int[][] e = {{0,1,2},{0,4,1},{4,5,4},{4,2,2},{1,2,3},{2,3,6},{5,3,1}};
        System.out.println(Arrays.toString(shortestPath(6, e, 0)));
    }
}
