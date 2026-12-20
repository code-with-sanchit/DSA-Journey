/**
 * Problem: Compute single-source shortest paths on non-negative weighted graph using Dijkstra
 * Difficulty: Medium
 * Pattern: Min-Heap Greedy Relaxation
 * Approach: Pop smallest tentative distance vertex from PriorityQueue and relax all adjacent edges.
 * TC: O((V + E) log V)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class DijkstraAlgorithm {

    static int[] dijkstra(int v, int[][] edges, int src) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[v];
        Arrays.fill(dist, INF);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, src});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (d > dist[u]) continue;
            for (int[] e : adj.get(u)) {
                int nd = d + e[1];
                if (nd < dist[e[0]]) {
                    dist[e[0]] = nd;
                    pq.offer(new int[]{nd, e[0]});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] e = {{0,1,4},{0,2,4},{1,2,2},{2,3,3},{2,4,1},{2,5,6},{3,5,2},{4,5,3}};
        System.out.println(Arrays.toString(dijkstra(6, e, 0)));
    }
}
