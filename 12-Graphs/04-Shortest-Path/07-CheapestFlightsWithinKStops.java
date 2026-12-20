/**
 * Problem: Find cheapest flight price from src to dst with at most K intermediate stops
 * Difficulty: Medium
 * Pattern: Stop-Bounded BFS / Bellman-Ford
 * Approach: Queue (stops, node, cost) in increasing stop order updating best cost per node while stops <= K.
 * TC: O(K * E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class CheapestFlightsWithinKStops {

    static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] f : flights) adj.get(f[0]).add(new int[]{f[1], f[2]});
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, src, 0});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int stops = cur[0], u = cur[1], cost = cur[2];
            if (stops > k) continue;
            for (int[] e : adj.get(u)) {
                int v = e[0], w = e[1];
                if (cost + w < dist[v]) {
                    dist[v] = cost + w;
                    q.offer(new int[]{stops + 1, v, dist[v]});
                }
            }
        }
        return (dist[dst] == Integer.MAX_VALUE) ? -1 : dist[dst];
    }

    public static void main(String[] args) {
        int[][] f = {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
        System.out.println(findCheapestPrice(4, f, 0, 3, 1));
        System.out.println(findCheapestPrice(4, f, 0, 3, 2));
    }
}
