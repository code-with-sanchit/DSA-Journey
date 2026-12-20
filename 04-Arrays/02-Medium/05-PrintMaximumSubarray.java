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

    // Optimal: Kadane tracking candidate start index whenever cur resets
    static int[] maxSubarrayOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        int cur = arr[0];
        int best = arr[0];
        int start = 0, bestL = 0, bestR = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > cur + arr[i]) {
                cur = arr[i];
                start = i;
            } else {
                cur += arr[i];
            }
            if (cur > best) {
                best = cur;
                bestL = start;
                bestR = i;
            }
        }
        return Arrays.copyOfRange(arr, bestL, bestR + 1);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(maxSubarrayBrute(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})));
        System.out.println(Arrays.toString(maxSubarrayOptimal(new int[]{5, 4, -1, 7, 8})));
        System.out.println(Arrays.toString(maxSubarrayOptimal(new int[]{-5, -1, -3})));
    }
}
