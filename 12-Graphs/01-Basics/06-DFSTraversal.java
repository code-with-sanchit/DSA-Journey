/**
 * Problem: Perform Depth-First Search traversal of a graph starting from node 0
 * Difficulty: Easy
 * Pattern: Recursive DFS
 * Approach: Mark current node visited, record it, and recurse into each unvisited neighbor.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.List;

class DFSTraversal {

    static void dfsHelper(int u, List<List<Integer>> adj, boolean[] vis, List<Integer> order) {
        vis[u] = true;
        order.add(u);
        for (int nei : adj.get(u)) {
            if (!vis[nei]) dfsHelper(nei, adj, vis, order);
        }
    }

    static List<Integer> dfs(int v, List<List<Integer>> adj, int start) {
        List<Integer> order = new ArrayList<>();
        if (v <= 0 || start < 0 || start >= v) return order;
        dfsHelper(start, adj, new boolean[v], order);
        return order;
    }

    public static void main(String[] args) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) adj.add(new ArrayList<>());
        int[][] e = {{0, 1}, {0, 2}, {1, 3}, {2, 4}};
        for (int[] edge : e) { adj.get(edge[0]).add(edge[1]); adj.get(edge[1]).add(edge[0]); }
        System.out.println(dfs(5, adj, 0));
        System.out.println(dfs(5, adj, 1));
    }
}
