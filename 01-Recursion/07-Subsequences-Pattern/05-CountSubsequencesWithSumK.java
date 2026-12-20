/**
 * Problem: Count subsequences whose elements sum to K (non-negative integers)
 * Difficulty: Medium
 * Pattern: Recursion / Memoization / DP
 * Approach: Explore take/skip recursively, cache (idx, sum) states, then tabulate bottom-up.
 * TC: O(2^N) brute, O(N * K) better/optimal
 * SC: O(N * K) better, O(K) optimal
 */

import java.util.Arrays;

class CountSubsequencesWithSumK {

    // Brute: pick/not-pick recursion
    static int rec(int[] arr, int idx, int sum, int k) {
        if (sum > k) {
            return 0;
        }
        if (idx == arr.length) {
            return (sum == k) ? 1 : 0;
        }
        return rec(arr, idx + 1, sum + arr[idx], k) + rec(arr, idx + 1, sum, k);
    }

    static int countBrute(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) {
            return 0;
        }
        return rec(arr, 0, 0, k);
    }
}
