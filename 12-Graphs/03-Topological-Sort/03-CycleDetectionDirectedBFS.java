/**
 * Problem: Detect a cycle in a directed graph using Kahn's BFS
 * Difficulty: Medium
 * Pattern: Kahn's Algorithm
 * Approach: If Kahn's topological ordering processes fewer than V vertices, the graph has a cycle.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class CycleDetectionDirectedBFS {

    static boolean hasCycle(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[] indeg = new int[v];
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); indeg[e[1]]++; }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < v; i++) if (indeg[i] == 0) q.offer(i);
        int seen = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            seen++;
            for (int nei : adj.get(u)) {
                if (--indeg[nei] == 0) q.offer(nei);
            }
        }
        return seen != v;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(4, new int[][]{{0, 1}, {1, 2}, {2, 0}}));
        System.out.println(hasCycle(4, new int[][]{{0, 1}, {1, 2}, {2, 3}}));
    }
}
