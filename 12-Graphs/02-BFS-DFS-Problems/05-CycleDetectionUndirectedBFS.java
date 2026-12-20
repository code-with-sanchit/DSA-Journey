/**
 * Problem: Detect a cycle in an undirected graph using BFS
 * Difficulty: Medium
 * Pattern: BFS with Parent Tracking
 * Approach: Queue (node, parent) pairs; encountering a visited neighbor other than parent proves a cycle.
 * TC: O(V + E)
 * SC: O(V)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class CycleDetectionUndirectedBFS {

    static boolean bfsCheck(int start, List<List<Integer>> adj, boolean[] vis) {
        Queue<int[]> q = new LinkedList<>();
        vis[start] = true;
        q.offer(new int[]{start, -1});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int u = cur[0], parent = cur[1];
            for (int v : adj.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    q.offer(new int[]{v, u});
                } else if (v != parent) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean hasCycle(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        boolean[] vis = new boolean[v];
        for (int i = 0; i < v; i++) {
            if (!vis[i] && bfsCheck(i, adj, vis)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(4, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 1}}));
        System.out.println(hasCycle(4, new int[][]{{0, 1}, {1, 2}, {2, 3}}));
    }
}
