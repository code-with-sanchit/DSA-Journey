/**
 * Problem: Return the contiguous subarray with the maximum sum
 * Difficulty: Medium
 * Pattern: Kadane's Algorithm with Index Tracking
 * Approach: Check every subarray as brute, or track start/end indices during Kadane single pass.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) extra (excluding returned slice)
 */

import java.util.Arrays;

class PrintMaximumSubarray {

    // Brute: track best [start, end] across all subarrays
    static int[] maxSubarrayBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        int best = arr[0];
        int bestL = 0, bestR = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum > best) {
                    best = sum;
                    bestL = i;
                    bestR = j;
                }
            }
        }
        return Arrays.copyOfRange(arr, bestL, bestR + 1);
    }
}
