/**
 * Problem: Compute topological sort of a DAG using Kahn's BFS algorithm
 * Difficulty: Medium
 * Pattern: Kahn's Indegree Queue
 * Approach: Enqueue all indegree-0 vertices, repeatedly pop and decrement neighbors' indegrees.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class TopoSortKahnsBFS {

    static int[] topoSort(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[] indeg = new int[v];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            indeg[e[1]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < v; i++) if (indeg[i] == 0) q.offer(i);
        int[] order = new int[v];
        int idx = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            order[idx++] = u;
            for (int nei : adj.get(u)) {
                if (--indeg[nei] == 0) q.offer(nei);
            }
        }
        return (idx == v) ? order : new int[0];
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(topoSort(6, new int[][]{{5, 2}, {5, 0}, {4, 0}, {4, 1}, {2, 3}, {3, 1}})));
    }
}
