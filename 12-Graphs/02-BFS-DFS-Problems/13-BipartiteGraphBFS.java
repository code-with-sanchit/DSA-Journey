/**
 * Problem: Check whether an undirected graph is bipartite using BFS two-coloring
 * Difficulty: Medium
 * Pattern: BFS Coloring
 * Approach: Color each component alternating 0 and 1; conflict between adjacent nodes means not bipartite.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class BipartiteGraphBFS {

    static boolean isBipartite(int[][] graph) {
        if (graph == null) return true;
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int s = 0; s < n; s++) {
            if (color[s] != -1) continue;
            Queue<Integer> q = new LinkedList<>();
            color[s] = 0;
            q.offer(s);
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v : graph[u]) {
                    if (color[v] == -1) {
                        color[v] = 1 - color[u];
                        q.offer(v);
                    } else if (color[v] == color[u]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isBipartite(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}));
        System.out.println(isBipartite(new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}));
    }
}
