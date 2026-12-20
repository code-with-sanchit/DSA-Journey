/**
 * Problem: Count Strongly Connected Components in a directed graph using Kosaraju's algorithm
 * Difficulty: Hard
 * Pattern: Two-Pass DFS (Kosaraju)
 * Approach: Sort vertices by finish time via DFS stack, reverse graph edges, then DFS in stack order counting SCCs.
 * TC: O(V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

class KosarajuSCC {

    static void dfs1(int u, List<List<Integer>> adj, boolean[] vis, Stack<Integer> st) {
        vis[u] = true;
        for (int v : adj.get(u)) if (!vis[v]) dfs1(v, adj, vis, st);
        st.push(u);
    }

    static void dfs2(int u, List<List<Integer>> rev, boolean[] vis) {
        vis[u] = true;
        for (int v : rev.get(u)) if (!vis[v]) dfs2(v, rev, vis);
    }

    static int countSCC(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>(), rev = new ArrayList<>();
        for (int i = 0; i < v; i++) { adj.add(new ArrayList<>()); rev.add(new ArrayList<>()); }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            rev.get(e[1]).add(e[0]);
        }
        boolean[] vis = new boolean[v];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < v; i++) if (!vis[i]) dfs1(i, adj, vis, st);
        Arrays.fill(vis, false);
        int scc = 0;
        while (!st.isEmpty()) {
            int u = st.pop();
            if (!vis[u]) {
                dfs2(u, rev, vis);
                scc++;
            }
        }
        return scc;
    }

    public static void main(String[] args) {
        System.out.println(countSCC(5, new int[][]{{0,2},{2,1},{1,0},{0,3},{3,4}}));
    }
}
