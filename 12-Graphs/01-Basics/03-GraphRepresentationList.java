/**
 * Problem: Represent an undirected graph using an adjacency list
 * Difficulty: Easy
 * Pattern: Graph Representation
 * Approach: For every edge (u, v), append v to adj[u] and u to adj[v].
 * TC: O(V + E)
 * SC: O(V + E)
 */

import java.util.ArrayList;
import java.util.List;

class GraphRepresentationList {

    static List<List<Integer>> buildList(int v, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        if (v <= 0) return adj;
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        if (edges != null) {
            for (int[] e : edges) {
                adj.get(e[0]).add(e[1]);
                adj.get(e[1]).add(e[0]);
            }
        }
        return adj;
    }

    public static void main(String[] args) {
        System.out.println(buildList(4, new int[][]{{0, 1}, {0, 2}, {1, 3}}));
        System.out.println(buildList(2, new int[0][0]));
    }
}
