/**
 * Problem: Reconstruct the shortest path from source to target using Dijkstra with parent pointers
 * Difficulty: Medium
 * Pattern: Dijkstra + Parent Reconstruction
 * Approach: Record parent[v] = u whenever edge (u, v) improves dist[v], then walk backward from target.
 * TC: O((V + E) log V)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

class PrintShortestPath {

    static List<Integer> shortestPath(int n, int[][] edges, int src, int dst) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[n], parent = new int[n];
        Arrays.fill(dist, INF);
        for (int i = 0; i < n; i++) parent[i] = i;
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
                    parent[e[0]] = u;
                    pq.offer(new int[]{nd, e[0]});
                }
            }
        }
        List<Integer> path = new ArrayList<>();
        if (dist[dst] == INF) return path;
        int cur = dst;
        while (parent[cur] != cur) {
            path.add(cur);
            cur = parent[cur];
        }
        path.add(src);
        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) {
        int[][] e = {{0,1,2},{1,4,5},{1,2,4},{0,3,1},{3,2,3},{2,4,1}};
        System.out.println(shortestPath(5, e, 0, 4));
    }
}
