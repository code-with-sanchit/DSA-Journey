/**
 * Problem: Add K new gas stations between sorted existing stations to minimize max adjacent gap
 * Difficulty: Hard
 * Pattern: Max-Heap / Binary Search on Doubles
 * Approach: Greedy place one station at a time as brute, use a max-heap as better, or binary search on double gap as optimal.
 * TC: O(K * N) brute, O((N + K) log N) better, O(N log(range / eps)) optimal
 * SC: O(N) brute/better, O(1) optimal
 */

import java.util.PriorityQueue;

class MinimizeMaxDistanceToGasStations {

    // Brute: place each new station in the gap with largest current section length
    static double minMaxDistBrute(int[] stations, int k) {
        if (stations == null || stations.length < 2 || k < 0) {
            return -1;
        }
        int gaps = stations.length - 1;
        int[] added = new int[gaps];
        for (int s = 0; s < k; s++) {
            double maxSec = -1;
            int bestIdx = 0;
            for (int i = 0; i < gaps; i++) {
                double sec = (double) (stations[i + 1] - stations[i]) / (added[i] + 1);
                if (sec > maxSec) {
                    maxSec = sec;
                    bestIdx = i;
                }
            }
            added[bestIdx]++;
        }
        double ans = 0;
        for (int i = 0; i < gaps; i++) {
            ans = Math.max(ans, (double) (stations[i + 1] - stations[i]) / (added[i] + 1));
        }
        return ans;
    }
}
