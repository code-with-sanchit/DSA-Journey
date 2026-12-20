/**
 * Problem: Find all eventual safe nodes in a directed graph in sorted order
 * Difficulty: Medium
 * Pattern: Reverse Graph + Kahn's BFS
 * Approach: Reverse all edges so terminal nodes have indegree 0, run Kahn's BFS, and sort collected safe nodes.
 * TC: O(V log V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class EventualSafeStates {

    static List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < n; i++) rev.add(new ArrayList<>());
        int[] indeg = new int[n];
        for (int u = 0; u < n; u++) {
            for (int v : graph[u]) {
                rev.get(v).add(u);
                indeg[u]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
        List<Integer> safe = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            safe.add(u);
            for (int prev : rev.get(u)) {
                if (--indeg[prev] == 0) q.offer(prev);
            }
        }
        Collections.sort(safe);
        return safe;
    }

    public static void main(String[] args) {
        System.out.println(eventualSafeNodes(new int[][]{{1,2},{2,3},{5},{0},{5},{},{}}));
        System.out.println(eventualSafeNodes(new int[][]{{1,2,3,4},{1,2},{3,4},{0,4},{}}));
    }
}
