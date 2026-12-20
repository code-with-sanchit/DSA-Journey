/**
 * Problem: All-pairs shortest paths using Floyd-Warshall dynamic programming
 * Difficulty: Medium
 * Pattern: All-Pairs Shortest Path DP
 * Approach: Try every intermediate vertex k updating dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]).
 * TC: O(V^3)
 * SC: O(V^2)
 */

import java.util.Arrays;

class FloydWarshall {

    static void floydWarshall(int[][] mat) {
        int n = mat.length;
        int INF = 1_000_000_000;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) mat[i][j] = 0;
                else if (mat[i][j] == -1) mat[i][j] = INF;
            }
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (mat[i][k] < INF && mat[k][j] < INF) {
                        mat[i][j] = Math.min(mat[i][j], mat[i][k] + mat[k][j]);
                    }
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == INF) mat[i][j] = -1;
            }
        }
    }

    public static void main(String[] args) {
        int[][] m = {{0, 1, 43}, {1, 0, 6}, {-1, -1, 0}};
        floydWarshall(m);
        System.out.println(Arrays.deepToString(m));
    }
}
