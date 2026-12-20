/**
 * Problem: Find the maximum value in every contiguous sliding window of size K
 * Difficulty: Hard
 * Pattern: Monotonic Deque
 * Approach: Scan each window as brute, or maintain a decreasing deque of indices as optimal.
 * TC: O(N * K) brute, O(N) optimal
 * SC: O(1) extra brute, O(K) optimal
 */

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class SlidingWindowMaximum {

    // Brute: scan k elements for every window
    static int[] maxWindowBrute(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) return new int[0];
        int[] res = new int[arr.length - k + 1];
        for (int i = 0; i <= arr.length - k; i++) {
            int mx = arr[i];
            for (int j = i + 1; j < i + k; j++) mx = Math.max(mx, arr[j]);
            res[i] = mx;
        }
        return res;
    }
}
