/**
 * Problem: Compute total weight of Minimum Spanning Tree using Prim's algorithm
 * Difficulty: Medium
 * Pattern: Min-Heap Greedy MST
 * Approach: Grow tree from node 0 always popping minimum weight edge leading to an unvisited node.
 * TC: O(E log V)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

class PrimsAlgorithm {

    static int mstWeight(int v, int[][] edges) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        boolean[] vis = new boolean[v];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0});
        int total = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int w = cur[0], u = cur[1];
            if (vis[u]) continue;
            vis[u] = true;
            total += w;
            for (int[] e : adj.get(u)) {
                if (!vis[e[0]]) pq.offer(new int[]{e[1], e[0]});
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(mstWeight(3, new int[][]{{0,1,5},{1,2,3},{0,2,1}}));
        System.out.println(mstWeight(5, new int[][]{{0,1,2},{0,3,6},{1,2,3},{1,3,8},{1,4,5},{2,4,7}}));
    }
}
