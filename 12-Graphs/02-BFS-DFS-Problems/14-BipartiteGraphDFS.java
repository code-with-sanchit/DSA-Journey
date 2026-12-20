/**
 * Problem: Check whether an undirected graph is bipartite using DFS two-coloring
 * Difficulty: Medium
 * Pattern: DFS Coloring
 * Approach: Assign color 0/1 recursively to uncolored neighbors; return false on same-color edge.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.Arrays;

class BipartiteGraphDFS {

    static boolean dfs(int u, int col, int[][] graph, int[] color) {
        color[u] = col;
        for (int v : graph[u]) {
            if (color[v] == -1) {
                if (!dfs(v, 1 - col, graph, color)) return false;
            } else if (color[v] == col) {
                return false;
            }
        }
        return true;
    }

    static boolean isBipartite(int[][] graph) {
        if (graph == null) return true;
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int i = 0; i < n; i++) {
            if (color[i] == -1 && !dfs(i, 0, graph, color)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isBipartite(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}));
        System.out.println(isBipartite(new int[][]{{1, 2}, {0, 2}, {0, 1}}));
    }
}
