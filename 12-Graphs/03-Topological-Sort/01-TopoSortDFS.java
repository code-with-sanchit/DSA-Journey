/**
 * Problem: Compute a topological ordering of a DAG using DFS
 * Difficulty: Medium
 * Pattern: DFS Postorder Stack
 * Approach: Push node to stack after visiting all outgoing neighbors, then pop stack into result.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

class TopoSortDFS {

    static void dfs(int u, List<List<Integer>> adj, boolean[] vis, Stack<Integer> st) {
        vis[u] = true;
        for (int v : adj.get(u)) {
            if (!vis[v]) dfs(v, adj, vis, st);
        }
        st.push(u);
    }

    static int[] topoSort(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) adj.get(e[0]).add(e[1]);
        boolean[] vis = new boolean[v];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < v; i++) {
            if (!vis[i]) dfs(i, adj, vis, st);
        }
        int[] res = new int[v];
        for (int i = 0; i < v; i++) res[i] = st.pop();
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(topoSort(6, new int[][]{{5, 2}, {5, 0}, {4, 0}, {4, 1}, {2, 3}, {3, 1}})));
    }
}
