/**
 * Problem: Find minimum multiplications (mod 100000) to reach end from start using array factors
 * Difficulty: Medium
 * Pattern: BFS on Modulo State Space
 * Approach: Treat 0..99999 as unweighted graph nodes; run BFS returning steps upon hitting end.
 * TC: O(100000 * arr.length)
 * SC: O(100000)
 */

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class MinimumMultiplicationsToReachEnd {

    static int minimumMultiplications(int[] arr, int start, int end) {
        int MOD = 100000;
        if (start == end) return 0;
        int[] dist = new int[MOD];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new LinkedList<>();
        dist[start] = 0;
        q.offer(start);
        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int f : arr) {
                int next = (int) (((long) cur * f) % MOD);
                if (dist[next] == -1) {
                    dist[next] = dist[cur] + 1;
                    if (next == end) return dist[next];
                    q.offer(next);
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(minimumMultiplications(new int[]{2, 5, 7}, 3, 30));
        System.out.println(minimumMultiplications(new int[]{3, 4, 65}, 7, 66175));
    }
}
