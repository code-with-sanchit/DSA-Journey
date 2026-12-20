/**
 * Problem: Detect a cycle in a directed graph using DFS recursion-stack tracking
 * Difficulty: Medium
 * Pattern: Directed DFS (3-Color / Path Visited)
 * Approach: Track state 0=unvisited, 1=on current path, 2=done; edge to state 1 means cycle.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.List;

class CycleDetectionDirectedDFS {

    static boolean dfs(int u, List<List<Integer>> adj, int[] state) {
        state[u] = 1;
        for (int v : adj.get(u)) {
            if (state[v] == 1) return true;
            if (state[v] == 0 && dfs(v, adj, state)) return true;
        }
        state[u] = 2;
        return false;
    }

    static boolean hasCycle(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) adj.get(e[0]).add(e[1]);
        int[] state = new int[v];
        for (int i = 0; i < v; i++) {
            if (state[i] == 0 && dfs(i, adj, state)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(4, new int[][]{{0, 1}, {1, 2}, {2, 0}, {2, 3}}));
        System.out.println(hasCycle(4, new int[][]{{0, 1}, {1, 2}, {2, 3}}));
    }
}
