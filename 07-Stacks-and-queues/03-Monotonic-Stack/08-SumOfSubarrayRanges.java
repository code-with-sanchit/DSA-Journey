/**
 * Problem: Sum of (max - min) over every contiguous subarray
 * Difficulty: Medium
 * Pattern: Monotonic Stack Contribution
 * Approach: Nested running min/max as brute, or subtract sum of subarray minimums from sum of subarray maximums.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Stack;

class SumOfSubarrayRanges {

    // Brute: track min and max for every subarray [i..j]
    static long rangesBrute(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        long total = 0;
        for (int i = 0; i < arr.length; i++) {
            int mn = arr[i], mx = arr[i];
            for (int j = i; j < arr.length; j++) {
                mn = Math.min(mn, arr[j]);
                mx = Math.max(mx, arr[j]);
                total += (mx - mn);
            }
        }
        return total;
    }
}
