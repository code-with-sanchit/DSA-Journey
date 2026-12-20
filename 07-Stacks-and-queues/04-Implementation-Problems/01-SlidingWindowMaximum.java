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

    // Optimal: monotonic decreasing deque holds useful candidate indices
    static int[] maxWindowOptimal(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) return new int[0];
        int n = arr.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) dq.pollLast();
            dq.offerLast(i);
            if (i >= k - 1) res[i - k + 1] = arr[dq.peekFirst()];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println(Arrays.toString(maxWindowBrute(a, 3)));
        System.out.println(Arrays.toString(maxWindowOptimal(a, 3)));
        System.out.println(Arrays.toString(maxWindowOptimal(new int[]{4, 2, 1}, 1)));
    }
}
