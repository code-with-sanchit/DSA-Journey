/**
 * Problem: For each queried index, count how many elements strictly greater lie to its right
 * Difficulty: Medium
 * Pattern: Query Scan / Merge Sort Counting
 * Approach: Scan rightward for each query as brute, or precompute counts for all indices via merge sort as optimal.
 * TC: O(Q * N) brute, O(N log N + Q) optimal
 * SC: O(Q) brute, O(N + Q) optimal
 */

import java.util.Arrays;

class NumberOfGreaterElementsToTheRight {

    // Brute: scan right for each query index
    static int[] countBrute(int[] arr, int[] queries) {
        if (arr == null || queries == null) return new int[0];
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int idx = queries[i];
            if (idx < 0 || idx >= arr.length) continue;
            int cnt = 0;
            for (int j = idx + 1; j < arr.length; j++) {
                if (arr[j] > arr[idx]) cnt++;
            }
            res[i] = cnt;
        }
        return res;
    }
}
