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

    // Better: max-heap picks the largest current section in O(log N)
    static double minMaxDistBetter(int[] stations, int k) {
        if (stations == null || stations.length < 2 || k < 0) {
            return -1;
        }
        int gaps = stations.length - 1;
        int[] added = new int[gaps];
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));
        for (int i = 0; i < gaps; i++) {
            pq.offer(new double[]{stations[i + 1] - stations[i], i});
        }
        for (int s = 0; s < k; s++) {
            double[] top = pq.poll();
            int idx = (int) top[1];
            added[idx]++;
            double newLen = (double) (stations[idx + 1] - stations[idx]) / (added[idx] + 1);
            pq.offer(new double[]{newLen, idx});
        }
        return pq.peek()[0];
    }

    // Optimal: binary search floating-point gap size to precision 1e-6
    static int stationsNeeded(int[] stations, double maxGap) {
        int cnt = 0;
        for (int i = 0; i < stations.length - 1; i++) {
            double diff = stations[i + 1] - stations[i];
            int inBetween = (int) (diff / maxGap);
            if (inBetween * maxGap == diff) {
                inBetween--;
            }
            cnt += inBetween;
        }
        return cnt;
    }

    static double minMaxDistOptimal(int[] stations, int k) {
        if (stations == null || stations.length < 2 || k < 0) {
            return -1;
        }
        double low = 0, high = 0;
        for (int i = 0; i < stations.length - 1; i++) {
            high = Math.max(high, stations[i + 1] - stations[i]);
        }
        while (high - low > 1e-6) {
            double mid = low + (high - low) / 2.0;
            if (stationsNeeded(stations, mid) <= k) {
                high = mid;
            } else {
                low = mid;
            }
        }
        return high;
    }

    public static void main(String[] args) {
        System.out.printf("%.4f%n", minMaxDistBrute(new int[]{1, 2, 3, 4, 5}, 4));
        System.out.printf("%.4f%n", minMaxDistBetter(new int[]{1, 13, 17, 23}, 5));
        System.out.printf("%.4f%n", minMaxDistOptimal(new int[]{1, 13, 17, 23}, 5));
    }
}
