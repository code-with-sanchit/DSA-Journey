/**
 * Problem: Find the city with fewest reachable neighbors within distanceThreshold (largest index on tie)
 * Difficulty: Medium
 * Pattern: Floyd-Warshall
 * Approach: Compute all-pairs shortest paths then count reachable cities per node within threshold.
 * TC: O(N^3)
 * SC: O(N^2)
 */

import java.util.Arrays;

class CityWithSmallestNumberOfNeighbours {

    static int findTheCity(int n, int[][] edges, int threshold) {
        int INF = 1_000_000_000;
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }
        for (int[] e : edges) {
            dist[e[0]][e[1]] = e[2];
            dist[e[1]][e[0]] = e[2];
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
        int bestCity = -1, bestCount = n + 1;
        for (int i = 0; i < n; i++) {
            int cnt = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] <= threshold) cnt++;
            }
            if (cnt <= bestCount) {
                bestCount = cnt;
                bestCity = i;
            }
        }
        return bestCity;
    }

    public static void main(String[] args) {
        System.out.println(findTheCity(4, new int[][]{{0,1,3},{1,2,1},{1,3,4},{2,3,1}}, 4));
        System.out.println(findTheCity(5, new int[][]{{0,1,2},{0,4,8},{1,2,3},{1,4,2},{2,3,1},{3,4,1}}, 2));
    }
}
