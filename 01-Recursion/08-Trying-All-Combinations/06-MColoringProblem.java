/**
 * Problem: Determine if an undirected graph can be colored with at most M colors so no adjacent nodes share a color
 * Difficulty: Medium
 * Pattern: Graph Backtracking
 * Approach: Try assigning colors 1..M to each vertex in order and backtrack when no color fits safely.
 *           Only backtracking solves the general M-coloring decision problem; no simpler polynomial approach exists.
 * TC: O(M^V)
 * SC: O(V) for colors array and recursion stack
 */

import java.util.ArrayList;
import java.util.List;

class MColoringProblem {

    static boolean isSafe(int node, int color, List<List<Integer>> adj, int[] colors) {
        for (int nei : adj.get(node)) {
            if (colors[nei] == color) {
                return false;
            }
        }
        return true;
    }

    // Backtracking: assign colors 1..m vertex by vertex
    static boolean solve(int node, int v, int m, List<List<Integer>> adj, int[] colors) {
        if (node == v) {
            return true;
        }
        for (int c = 1; c <= m; c++) {
            if (isSafe(node, c, adj, colors)) {
                colors[node] = c;
                if (solve(node + 1, v, m, adj, colors)) {
                    return true;
                }
                colors[node] = 0;
            }
        }
        return false;
    }

    static boolean graphColoring(int v, int[][] edges, int m) {
        if (v <= 0 || m <= 0) {
            return false;
        }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        if (edges != null) {
            for (int[] e : edges) {
                adj.get(e[0]).add(e[1]);
                adj.get(e[1]).add(e[0]);
            }
        }
        int[] colors = new int[v];
        return solve(0, v, m, adj, colors);
    }

    public static void main(String[] args) {
        int[][] e1 = {{0, 1}, {1, 2}, {2, 3}, {3, 0}, {0, 2}};
        System.out.println("m=3: " + graphColoring(4, e1, 3));
        System.out.println("m=2: " + graphColoring(4, e1, 2));
        System.out.println("triangle m=3: " + graphColoring(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}, 3));
    }
}
