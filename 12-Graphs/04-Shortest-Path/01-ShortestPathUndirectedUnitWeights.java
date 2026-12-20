/**
 * Problem: Find shortest distance from source to every node in an unweighted undirected graph
 * Difficulty: Medium
 * Pattern: BFS Shortest Path
 * Approach: Standard BFS from source assigns exact minimum edge count on first visit.
 * TC: O(V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class ShortestPathUndirectedUnitWeights {

    static int[] shortestPath(int v, int[][] edges, int src) {
        int[] dist = new int[v];
        Arrays.fill(dist, -1);
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        Queue<Integer> q = new LinkedList<>();
        dist[src] = 0;
        q.offer(src);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int nei : adj.get(u)) {
                if (dist[nei] == -1) {
                    dist[nei] = dist[u] + 1;
                    q.offer(nei);
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] e = {{0,1},{0,3},{3,4},{4,5},{5,6},{1,2},{2,6},{6,7},{7,8},{6,8}};
        System.out.println(Arrays.toString(shortestPath(9, e, 0)));
    }
}
