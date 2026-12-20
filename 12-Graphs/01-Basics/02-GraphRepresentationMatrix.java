/**
 * Problem: Represent an undirected graph using an adjacency matrix
 * Difficulty: Easy
 * Pattern: Graph Representation
 * Approach: Set mat[u][v] = mat[v][u] = 1 for every undirected edge.
 * TC: O(V^2 + E)
 * SC: O(V^2)
 */

import java.util.Arrays;

class GraphRepresentationMatrix {

    static int[][] buildMatrix(int v, int[][] edges) {
        if (v <= 0) return new int[0][0];
        int[][] mat = new int[v][v];
        if (edges != null) {
            for (int[] e : edges) {
                mat[e[0]][e[1]] = 1;
                mat[e[1]][e[0]] = 1;
            }
        }
        return mat;
    }

    public static void main(String[] args) {
        int[][] m = buildMatrix(4, new int[][]{{0, 1}, {1, 2}, {2, 3}});
        System.out.println(Arrays.deepToString(m));
        System.out.println("edge 0-1: " + m[0][1] + " edge 0-3: " + m[0][3]);
    }
}
