/**
 * Problem: Perform Breadth-First Search traversal of a graph starting from node 0
 * Difficulty: Easy
 * Pattern: BFS Queue
 * Approach: Mark start visited, enqueue it, and explore neighbors level by level.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class BFSTraversal {

    static List<Integer> bfs(int v, List<List<Integer>> adj, int start) {
        List<Integer> order = new ArrayList<>();
        if (v <= 0 || start < 0 || start >= v) return order;
        boolean[] vis = new boolean[v];
        Queue<Integer> q = new LinkedList<>();
        vis[start] = true;
        q.offer(start);
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int nei : adj.get(u)) {
                if (!vis[nei]) {
                    vis[nei] = true;
                    q.offer(nei);
                }
            }
        }
        return order;
    }

    public static void main(String[] args) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) adj.add(new ArrayList<>());
        int[][] e = {{0, 1}, {0, 2}, {1, 3}, {2, 4}};
        for (int[] edge : e) { adj.get(edge[0]).add(edge[1]); adj.get(edge[1]).add(edge[0]); }
        System.out.println(bfs(5, adj, 0));
        System.out.println(bfs(5, adj, 2));
    }
}
