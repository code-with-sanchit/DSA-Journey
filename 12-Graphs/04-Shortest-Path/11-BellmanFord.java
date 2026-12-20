/**
 * Problem: Single-source shortest paths supporting negative edge weights and detecting negative cycles
 * Difficulty: Medium
 * Pattern: Edge Relaxation (V - 1 Passes)
 * Approach: Relax all edges V - 1 times; one extra pass that still improves signals a negative cycle.
 * TC: O(V * E)
 * SC: O(V)
 */

import java.util.Arrays;

class BellmanFord {

    static int[] bellmanFord(int v, int[][] edges, int src) {
        int INF = 1_000_000_000;
        int[] dist = new int[v];
        Arrays.fill(dist, INF);
        dist[src] = 0;
        for (int i = 0; i < v - 1; i++) {
            for (int[] e : edges) {
                int u = e[0], dst = e[1], w = e[2];
                if (dist[u] != INF && dist[u] + w < dist[dst]) {
                    dist[dst] = dist[u] + w;
                }
            }
        }
        for (int[] e : edges) {
            int u = e[0], dst = e[1], w = e[2];
            if (dist[u] != INF && dist[u] + w < dist[dst]) {
                return new int[]{-1};
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(bellmanFord(3, new int[][]{{0,1,5},{1,0,3},{1,2,-1},{2,0,1}}, 2)));
        System.out.println(Arrays.toString(bellmanFord(2, new int[][]{{0,1,-1},{1,0,-1}}, 0)));
    }
}
