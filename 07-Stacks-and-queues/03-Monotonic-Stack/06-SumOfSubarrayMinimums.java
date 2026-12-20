/**
 * Problem: Sum of the minimum element across every contiguous subarray modulo 1e9 + 7
 * Difficulty: Medium
 * Pattern: Monotonic Stack Contribution
 * Approach: Check every subarray min as brute, or count subarrays where each element is min using PSE/NSE stacks.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Stack;

class SumOfSubarrayMinimums {

    static final int MOD = 1_000_000_007;

    // Brute: track running minimum for each subarray [i..j]
    static int sumMinsBrute(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        long total = 0;
        for (int i = 0; i < arr.length; i++) {
            int mn = arr[i];
            for (int j = i; j < arr.length; j++) {
                mn = Math.min(mn, arr[j]);
                total = (total + mn) % MOD;
            }
        }
        return (int) total;
    }
}
